import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;
//Code for task one and two was written by Claude
/**
 * Mash sketches, the estimate of the Jaccard index and the Mash distance
 * Sequence Bioinformatics, WS 2026/27, Assignment 7
 * YOUR NAME(S)
 *
 * Usage: java Mash_Becker_Ropertz k s directory-of-FastA-files
 */
public class Mash_Becker_Ropertz {
	public static void main(String[] args) throws IOException {
		if (args.length != 3)
			throw new IOException("Usage: Mash_YOUR_NAME k s directory-of-FastA-files");

		var k = Integer.parseInt(args[0]); // word length, at most 31
		var s = Integer.parseInt(args[1]); // sketch size

		// load the genomes: one FastA file per genome, named by the file, in alphabetical order
		var directory = new File(args[2]);
		var files = directory.list((dir, name) -> name.endsWith(".fasta"));
		if (files == null || files.length == 0)
			throw new IOException("Not a directory, or no .fasta files found: " + args[2]);
		Arrays.sort(files);
		var names = new ArrayList<String>();
		var genomes = new ArrayList<String>();
		for (var file : files) {
			names.add(file.replaceAll("\\.fasta$", ""));
			genomes.add(loadSequence(new File(directory, file)));
		}
		var n = genomes.size();
		// don't change anything above here (except for adding your name)

		// Task 1: a sketch is a sorted set of hash values; implement computeSketch() below
		var sketches = new ArrayList<SortedSet<Long>>();
		for (var genome : genomes)
			sketches.add(computeSketch(k, s, genome));

		System.out.printf("Mash k=%d s=%d genomes=%d%n", k, s, n);
		System.out.println("Sketches (the five smallest values):");
		for (var i = 0; i < n; i++) {
			var first = sketches.get(i).stream().limit(5).map(String::valueOf).toList();
			System.out.printf("%-12s %d values: %s%n", names.get(i), sketches.get(i).size(), String.join(" ", first));
		}

		// Task 2: implement countShared() and computeMashDistance() below
		var shared = new int[n][n];
		var distance = new double[n][n];
		for (var i = 0; i < n; i++) {
			for (var j = 0; j < n; j++) {
				if (i != j) {
					shared[i][j] = countShared(s, sketches.get(i), sketches.get(j));
					distance[i][j] = computeMashDistance(k, (double) shared[i][j] / s);
				}
			}
		}

		System.out.println("Shared values of the merged sketches:");
		for (var i = 0; i < n; i++) {
			System.out.printf("%-12s", names.get(i));
			for (var j = 0; j < n; j++)
				System.out.printf(" %6s", i == j ? "-" : String.valueOf(shared[i][j]));
			System.out.println();
		}

		// the distance matrix in Phylip format, which SplitsTree reads
		System.out.println("Mash distances:");
		System.out.println(n);
		for (var i = 0; i < n; i++) {
			System.out.printf("%-12s", names.get(i));
			for (var j = 0; j < n; j++)
				System.out.printf(" %.4f", distance[i][j]);
			System.out.println();
		}
	}

	/**
	 * The hash value of a k-mer over A, C, G, T: the k-mer is read as a number x in base 4
	 * (A = 0, C = 1, G = 2, T = 3), and the hash value is 2654435761 * x mod 4^k.
	 * Provided; don't change it. (The multiplication may overflow a long. This does no harm,
	 * because 4^k is a power of two.)
	 *
	 * @param kmer a word over A, C, G, T of length at most 31
	 * @return its hash value, between 0 and 4^k - 1
	 */
	public static long hash(String kmer) {
		var x = 0L;
		for (var i = 0; i < kmer.length(); i++)
			x = 4 * x + "ACGT".indexOf(kmer.charAt(i));
		return (2654435761L * x) & ((1L << (2 * kmer.length())) - 1);
	}

	/**
	 * the reverse complement of a DNA sequence over A, C, G, T
	 *
	 * @param dna the sequence
	 * @return its reverse complement
	 */
	public static String computeReverseComplement(String dna) {
		var buf = new StringBuilder();
		// todo (Task 1): please implement
		for (var i = dna.length() - 1; i >= 0; i--) {
			var c = dna.charAt(i);
			if (c == 'A')
				buf.append('T');
			else if (c == 'C')
				buf.append('G');
			else if (c == 'G')
				buf.append('C');
			else if (c == 'T')
				buf.append('A');
			else
				buf.append(c);
		}
		return buf.toString();
	}

	/**
	 * computes the bottom sketch of a genome (Algorithm 14.1): the s smallest hash values of its
	 * canonical k-mers. The canonical k-mer is the lexicographically smaller of a k-mer and its
	 * reverse complement. A k-mer that contains a letter other than A, C, G, T is skipped.
	 *
	 * @param k      the word length
	 * @param s      the sketch size
	 * @param genome the sequence, in upper case
	 * @return the sketch
	 */
	public static SortedSet<Long> computeSketch(int k, int s, String genome) {
		var sketch = new TreeSet<Long>();
		// todo (Task 1): please implement, using hash() and computeReverseComplement()
		for (var i = 0; i + k <= genome.length(); i++) {
			var kmer = genome.substring(i, i + k);

			var valid = true;
			for (var j = 0; j < k; j++) {
				if ("ACGT".indexOf(kmer.charAt(j)) == -1)
					valid = false;
			}
			if (!valid)
				continue;

			var reverse = computeReverseComplement(kmer);
			var canonical = kmer;
			if (reverse.compareTo(kmer) < 0)
				canonical = reverse;

			sketch.add(hash(canonical));
			if (sketch.size() > s)
				sketch.remove(sketch.last());
		}
		return sketch;
	}

	/**
	 * the numerator of the estimate of the Jaccard index (Section 14.1.3): the number of values
	 * of the merged sketch S(A u B), the s smallest values of the two sketches together, that
	 * occur in both sketches
	 *
	 * @param s       the sketch size
	 * @param sketchA the sketch of the first genome
	 * @param sketchB the sketch of the second genome
	 * @return the number of shared values of the merged sketch
	 */
	public static int countShared(int s, SortedSet<Long> sketchA, SortedSet<Long> sketchB) {
		// todo (Task 2): please implement
		// merged sketch: the s smallest values of both sketches together
		var merged = new TreeSet<Long>(sketchA);
		merged.addAll(sketchB);

		var count = 0;
		var seen = 0;
		for (var value : merged) {
			if (seen == s)
				break;
			seen++;
			// count the value only if it occurs in both sketches
			if (sketchA.contains(value) && sketchB.contains(value))
				count++;
		}
		return count;
	}

	/**
	 * the Mash distance for an estimate of the Jaccard index (Section 14.1.5); 1 if the estimate is 0
	 *
	 * @param k       the word length
	 * @param jaccard the estimate of the Jaccard index
	 * @return the Mash distance
	 */
	public static double computeMashDistance(int k, double jaccard) {
		// todo (Task 2): please implement
		if (jaccard == 0)
			return 1;
		// D = -1/k * ln(2J / (1 + J)); adding 0.0 avoids printing -0.0000 when J = 1
		return -Math.log(2 * jaccard / (1 + jaccard)) / k + 0.0;
	}

	// reading FastA; please don't change anything below here

	/**
	 * loads the sequences of a FastA file and concatenates them, in upper case
	 */
	public static String loadSequence(File file) throws IOException {
		var buf = new StringBuilder();
		for (var line : Files.readAllLines(file.toPath())) {
			if (!line.startsWith(">"))
				buf.append(line.replaceAll("\\s+", ""));
		}
		if (buf.isEmpty())
			throw new IOException("No sequence found in file: " + file);
		return buf.toString().toUpperCase();
	}
}
