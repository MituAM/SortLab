import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Scanner;

/**
 * SortLab - a small console tool for exploring sorting algorithms.
 *
 * Usage: java SortLab <input-file>
 *
 * The input file should contain whole numbers separated by spaces,
 * commas or new lines. The program offers two things:
 *   1) a complexity analysis of the loaded data, with a recommendation
 *   2) actually sorting the data with an algorithm of your choice,
 *      writing the result to a new file and reporting the time taken
 */
public class SortLab {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java SortLab <input-file>");
            return;
        }

        long[] numbers;
        try {
            numbers = readNumbers(Paths.get(args[0]));
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.out.println("Found something that is not a whole number: " + e.getMessage());
            return;
        }

        if (numbers.length == 0) {
            System.out.println("The input file is empty - nothing to sort.");
            return;
        }

        System.out.println("Loaded " + numbers.length + " numbers from " + args[0]);

        Scanner console = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("What would you like to do?");
            System.out.println("  1) Analyse the data and estimate algorithm complexity");
            System.out.println("  2) Sort the data with an algorithm of your choice");
            System.out.println("  3) Quit");
            System.out.print("> ");

            String choice = console.nextLine().trim();
            switch (choice) {
                case "1":
                    Analyzer.printReport(numbers);
                    break;
                case "2":
                    runSortMenu(console, numbers, args[0]);
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Please enter 1, 2 or 3.");
            }
        }
        console.close();
    }

    /**
     * Reads every whole number from the given file. Numbers may be
     * separated by any mix of whitespace and commas.
     */
    private static long[] readNumbers(Path file) throws IOException {
        byte[] bytes = Files.readAllBytes(file);
        String content = new String(bytes);
        String[] tokens = content.split("[,\\s]+");

        long[] result = new long[tokens.length];
        int count = 0;
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue; // happens if the file starts with whitespace
            }
            result[count++] = Long.parseLong(token);
        }
        // trim the array in case empty tokens were skipped
        return Arrays.copyOf(result, count);
    }

    /**
     * Lets the user pick an algorithm, sorts a copy of the data with it,
     * writes the sorted numbers to a new file and prints the time taken.
     * We sort a copy so the user can try several algorithms on the same
     * (unsorted) data in one session.
     */
    private static void runSortMenu(Scanner console, long[] original, String inputFileName) {
        System.out.println();
        System.out.println("Pick an algorithm:");
        System.out.println("  1) Bubble sort");
        System.out.println("  2) Insertion sort");
        System.out.println("  3) Merge sort");
        System.out.println("  4) Quick sort");
        System.out.print("> ");

        String choice = console.nextLine().trim();
        long[] data = Arrays.copyOf(original, original.length);
        String algorithmName;

        // Time only the sort itself, not the file I/O around it.
        long startTime = System.nanoTime();
        switch (choice) {
            case "1":
                Sorts.bubbleSort(data);
                algorithmName = "bubble sort";
                break;
            case "2":
                Sorts.insertionSort(data);
                algorithmName = "insertion sort";
                break;
            case "3":
                Sorts.mergeSort(data);
                algorithmName = "merge sort";
                break;
            case "4":
                Sorts.quickSort(data);
                algorithmName = "quick sort";
                break;
            default:
                System.out.println("Please enter a number between 1 and 4.");
                return;
        }
        long elapsedNanos = System.nanoTime() - startTime;

        // e.g. "data.txt" -> "data.sorted.txt" (also works for names
        // without an extension; slashes are excluded so a dot in a
        // directory name is not mistaken for the extension)
        String outputFileName = inputFileName.replaceFirst("(\\.[^./\\\\]+)?$", ".sorted.txt");
        try {
            writeNumbers(Paths.get(outputFileName), data);
        } catch (IOException e) {
            System.out.println("Sorting worked, but writing the output failed: " + e.getMessage());
            return;
        }

        System.out.println();
        System.out.println("Sorted " + data.length + " numbers with " + algorithmName
                + " in " + formatDuration(elapsedNanos));
        System.out.println("Result written to " + outputFileName);
    }

    /** Writes the numbers to the given file, one per line. */
    private static void writeNumbers(Path file, long[] numbers) throws IOException {
        StringBuilder out = new StringBuilder();
        for (long number : numbers) {
            out.append(number).append(System.lineSeparator());
        }
        Files.write(file, out.toString().getBytes());
    }

    /** Turns nanoseconds into something humans actually want to read. */
    private static String formatDuration(long nanos) {
        if (nanos < 1_000_000) {
            return String.format("%.1f microseconds", nanos / 1_000.0);
        }
        if (nanos < 1_000_000_000) {
            return String.format("%.2f milliseconds", nanos / 1_000_000.0);
        }
        return String.format("%.2f seconds", nanos / 1_000_000_000.0);
    }
}
