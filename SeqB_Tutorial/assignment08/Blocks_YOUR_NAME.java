import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Breakpoint analysis and refinement of locally collinear blocks (Algorithms 14.2 and 14.3)
 * Sequence Bioinformatics, WS 2026/27, Assignment 8
 * YOUR NAME(S)
 *
 * Usage: java Blocks_YOUR_NAME anchors-file w
 */
public class Blocks_YOUR_NAME {
	/**
	 * an anchor (a multi-MUM): its number, its length and its position in every genome;
	 * pos[0] is the position in G1 and is positive, a negative pos[i] means the reverse strand of genome i+1
	 */
	record Anchor(int number, int length, int[] pos) {
	}

	public static void main(String[] args) throws IOException {
		if (args.length != 2)
			throw new IOException("Usage: Blocks_YOUR_NAME anchors-file w");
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
		// todo: implement (Task 3)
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
		// todo: implement (Task 3); use computeBlocks() and weight()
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
