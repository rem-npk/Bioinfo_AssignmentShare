import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
// Code by Claude
/**
 * Breakpoint analysis and refinement of locally collinear blocks (Algorithms 14.2 and 14.3)
 * Sequence Bioinformatics, WS 2026/27, Assignment 8
 * Becker_Ropertz (S)
 *
 * Usage: java Blocks_Becker_Ropertz anchors-file w
 */
public class Blocks_Becker_Ropertz {
	/**
	 * an anchor (a multi-MUM): its number, its length and its position in every genome;
	 * pos[0] is the position in G1 and is positive, a negative pos[i] means the reverse strand of genome i+1
	 */
	record Anchor(int number, int length, int[] pos) {
	}

	public static void main(String[] args) throws IOException {
		if (args.length != 2)
			throw new IOException("Usage: Blocks_Becker_Ropertz anchors-file w");
		var anchors = loadAnchors(Path.of(args[0]));
		var w = Integer.parseInt(args[1]); // minimum weight of a block
		// don't change anything above here (except for adding your name)

		System.out.printf("Blocks anchors=%d genomes=%d w=%d%n", anchors.size(), anchors.get(0).pos().length, w);

		// Task 3 (a): implement computeBlocks() below
		var blocks = computeBlocks(anchors);
		System.out.printf("Before refinement: %d anchors, %d blocks%n", anchors.size(), blocks.size());
		printBlocks(blocks);

		// Task 3 (a): implement refine() below
		var kept = refine(anchors, w);
		blocks = computeBlocks(kept);
		System.out.printf("After refinement: %d anchors, %d blocks%n", kept.size(), blocks.size());
		printBlocks(blocks);
	}

	/**
	 * breakpoint analysis, Algorithm 14.2
	 *
	 * @param anchors the anchors, sorted by their position in G1
	 * @return the maximal locally collinear blocks, each a list of anchors, in the order of G1
	 */
	public static List<List<Anchor>> computeBlocks(List<Anchor> anchors) {
		var blocks = new ArrayList<List<Anchor>>();
		var n = anchors.size();
		if (n == 0)
			return blocks; // nothing left, so there are no blocks

		var numGenomes = anchors.get(0).pos().length;

		// Step 1: for every genome g, compute the rank of every anchor in the order of that genome.
		// The sign of a position only gives the strand, so we compare the absolute values.
		// rank[g][j] = place of anchor j (index in the G1 order) in genome g, counting from 0
		var rank = new int[numGenomes][n];
		for (var g = 0; g < numGenomes; g++) {
			for (var j = 0; j < n; j++) {
				// the rank of anchor j = the number of anchors that lie before it in genome g
				var count = 0;
				for (var i = 0; i < n; i++)
					if (Math.abs(anchors.get(i).pos()[g]) < Math.abs(anchors.get(j).pos()[g]))
						count++;
				rank[g][j] = count;
			}
		}

		// Step 2: go through the anchors in the order of G1 and open a new block
		// whenever there is a breakpoint between anchor j-1 and anchor j
		var current = new ArrayList<Anchor>();
		current.add(anchors.get(0));
		for (var j = 1; j < n; j++) {
			var breakpoint = false;
			for (var g = 1; g < numGenomes; g++) {
				var prevForward = anchors.get(j - 1).pos()[g] > 0;
				var thisForward = anchors.get(j).pos()[g] > 0;
				if (prevForward != thisForward) {
					breakpoint = true; // the orientation changes
				} else if (prevForward) {
					// both on the forward strand: j must come directly after j-1 in genome g
					if (rank[g][j] != rank[g][j - 1] + 1)
						breakpoint = true;
				} else {
					// both on the reverse strand: j must come directly before j-1 in genome g
					if (rank[g][j] != rank[g][j - 1] - 1)
						breakpoint = true;
				}
			}
			if (breakpoint) {
				blocks.add(current); // close the block and start a new one
				current = new ArrayList<>();
			}
			current.add(anchors.get(j));
		}
		blocks.add(current); // the last block
		return blocks;
	}

	/**
	 * refinement, Algorithm 14.3: remove the lightest block (the first one, if several are lightest)
	 * and recompute the blocks, until every block has weight at least w
	 *
	 * @param anchors the anchors, sorted by their position in G1
	 * @param w       the minimum weight
	 * @return the anchors that remain, sorted by their position in G1
	 */
	public static List<Anchor> refine(List<Anchor> anchors, int w) {
		var kept = new ArrayList<>(anchors);
		while (true) {
				var blocks = computeBlocks(kept);

				// find the lightest block; "<" (not "<=") keeps the first one if several are lightest
				List<Anchor> lightest = null;
				for (var block : blocks)
					if (lightest == null || weight(block) < weight(lightest))
						lightest = block;

				// stop if nothing is left or if even the lightest block is heavy enough
				if (lightest == null || weight(lightest) >= w)
					break;

				kept.removeAll(lightest); // remove all anchors of the lightest block, then recompute
			}
			return kept;
	}

	/**
	 * the weight of a block: the total length of its anchors
	 */
	public static int weight(List<Anchor> block) {
		var weight = 0;
		for (var anchor : block)
			weight += anchor.length();
		return weight;
	}

	public static void printBlocks(List<List<Anchor>> blocks) {
		for (var b = 0; b < blocks.size(); b++) {
			var buf = new StringBuilder();
			for (var anchor : blocks.get(b))
				buf.append(" ").append(anchor.number());
			System.out.printf("block %d: weight %d, anchors%s%n", b + 1, weight(blocks.get(b)), buf);
		}
	}

	/**
	 * load the anchors: one per line, the length and then the position in every genome;
	 * lines that start with # are comments. The anchors are numbered 1, 2, ... in the order of the file,
	 * which must be the order of their positions in G1
	 */
	public static List<Anchor> loadAnchors(Path file) throws IOException {
		var anchors = new ArrayList<Anchor>();
		for (var line : Files.readAllLines(file)) {
			line = line.trim();
			if (line.isEmpty() || line.startsWith("#"))
				continue;
			var tokens = line.split("\\s+");
			var pos = new int[tokens.length - 1];
			for (var i = 0; i < pos.length; i++)
				pos[i] = Integer.parseInt(tokens[i + 1]);
			if (pos[0] <= 0 || (!anchors.isEmpty() && pos[0] <= anchors.get(anchors.size() - 1).pos()[0]))
				throw new IOException("Anchors must be sorted by their position in G1, which must be positive: " + line);
			anchors.add(new Anchor(anchors.size() + 1, Integer.parseInt(tokens[0]), pos));
		}
		if (anchors.isEmpty())
			throw new IOException("No anchors found in " + file);
		return anchors;
	}
}
