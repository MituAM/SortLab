/**
 * Looks at the loaded data and prints an estimate of how each sorting
 * algorithm would behave on it, plus a recommendation.
 *
 * The estimates are based on two things we can measure cheaply:
 *   - n, the number of elements
 *   - how "pre-sorted" the data already is (fraction of neighbouring
 *     pairs that are already in the right order)
 */
public class Analyzer {

    public static void printReport(long[] data) {
        int n = data.length;
        double sortedness = measureSortedness(data);

        // rough operation counts for the two complexity classes
        long quadraticOps = (long) n * n;
        long linearithmicOps = (long) Math.ceil(n * log2(n));

        System.out.println();
        System.out.println("=== Complexity analysis ===");
        System.out.printf("Elements:        %,d%n", n);
        System.out.printf("Pre-sortedness:  %.0f%% of neighbouring pairs already in order%n",
                sortedness * 100);
        System.out.println();

        // Header and one row per algorithm. The "est. operations" column
        // is the dominant term of the average case, just to give a feel
        // for the difference between n^2 and n log n on THIS data.
        System.out.printf("%-15s %-12s %-12s %-12s %-8s %s%n",
                "Algorithm", "Best", "Average", "Worst", "Space", "Est. operations");
        System.out.printf("%-15s %-12s %-12s %-12s %-8s %,d%n",
                "Bubble sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)", quadraticOps);
        System.out.printf("%-15s %-12s %-12s %-12s %-8s %,d%n",
                "Insertion sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)",
                estimateInsertionOps(n, sortedness));
        System.out.printf("%-15s %-12s %-12s %-12s %-8s %,d%n",
                "Merge sort", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)", linearithmicOps);
        System.out.printf("%-15s %-12s %-12s %-12s %-8s %,d%n",
                "Quick sort", "O(n log n)", "O(n log n)", "O(n^2)", "O(log n)", linearithmicOps);

        System.out.println();
        System.out.println("Recommendation: " + recommend(n, sortedness));
    }

    /**
     * Returns the fraction (0.0 to 1.0) of adjacent pairs that are
     * already in ascending order. 1.0 means fully sorted, around 0.5 is
     * typical for random data.
     */
    private static double measureSortedness(long[] data) {
        if (data.length < 2) {
            return 1.0;
        }
        int orderedPairs = 0;
        for (int i = 0; i < data.length - 1; i++) {
            if (data[i] <= data[i + 1]) {
                orderedPairs++;
            }
        }
        return (double) orderedPairs / (data.length - 1);
    }

    /**
     * Insertion sort does roughly one comparison per inversion, so on
     * nearly-sorted data its real cost is far below n^2. We scale the
     * quadratic estimate down by how disordered the data is.
     */
    private static long estimateInsertionOps(int n, double sortedness) {
        double disorder = 1.0 - sortedness;
        // at least n operations: even sorted data needs one full pass
        return Math.max(n, (long) (n * (double) n * disorder));
    }

    private static String recommend(int n, double sortedness) {
        if (n <= 64) {
            return "Insertion sort - the dataset is tiny, so the low overhead of a "
                    + "simple O(n^2) algorithm beats the bookkeeping of the fancy ones.";
        }
        if (sortedness >= 0.95) {
            return "Insertion sort - the data is nearly sorted already, so it will "
                    + "run close to O(n) here.";
        }
        return "Quick sort - best average performance on data this size and it sorts "
                + "in place. Pick merge sort instead if you need a guaranteed "
                + "O(n log n) worst case or a stable sort.";
    }

    private static double log2(int x) {
        return Math.log(x) / Math.log(2);
    }
}
