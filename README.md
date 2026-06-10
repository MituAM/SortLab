# SortLab [![CI](https://github.com/MituAM/SortLab/actions/workflows/ci.yml/badge.svg)](https://github.com/MituAM/SortLab/actions/workflows/ci.yml)

A small, dependency-free Java console application for exploring classic sorting
algorithms. Point it at a file of numbers and it will:

1. **Analyse** the data and estimate the time and space complexity of each
   algorithm on *that specific dataset*, including a recommendation for which
   one to use.
2. **Sort** the data with an algorithm of your choice, write the result to a
   new file, and report how long the sort actually took.

## Algorithms included

| Algorithm      | Best       | Average    | Worst      | Space    | Notes                                  |
|----------------|------------|------------|------------|----------|----------------------------------------|
| Bubble sort    | O(n)       | O(n²)      | O(n²)      | O(1)     | Early exit when a pass makes no swaps  |
| Insertion sort | O(n)       | O(n²)      | O(n²)      | O(1)     | Excellent on small or nearly-sorted data |
| Merge sort     | O(n log n) | O(n log n) | O(n log n) | O(n)     | Stable, guaranteed worst case          |
| Quick sort     | O(n log n) | O(n log n) | O(n²)      | O(log n) | Random pivot to avoid the worst case   |

## Requirements

- Java 8 or newer

## Building

```bash
javac *.java
```

## Testing

Unit tests live in `SortsTest.java` (JUnit 5, no build tool required).
CI downloads the JUnit standalone JAR automatically. To run tests locally:

```bash
# download the runner once
mkdir -p lib
curl -fsSL -o lib/junit.jar https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

# compile and run
javac *.java
javac -cp .:lib/junit.jar -d . test/SortsTest.java
java -jar lib/junit.jar execute --class-path . --scan-class-path
```

The CI workflow (`.github/workflows/ci.yml`) runs on every push and pull request.
It compiles, runs the 33 unit tests, then pipes menu choices into the program to
verify that each algorithm actually produces a sorted output file.

## Running

```bash
java SortLab <input-file>
```

A sample dataset with 500 random integers is included:

```bash
java SortLab sample-data.txt
```

### Input format

A plain text file containing whole numbers separated by spaces, commas,
or new lines — any mix of the three works:

```
42, 17 8
99
3 1024
```

### Example session

```
Loaded 500 numbers from sample-data.txt

What would you like to do?
  1) Analyse the data and estimate algorithm complexity
  2) Sort the data with an algorithm of your choice
  3) Quit
> 1

=== Complexity analysis ===
Elements:        500
Pre-sortedness:  51% of neighbouring pairs already in order

Algorithm       Best         Average      Worst        Space    Est. operations
Bubble sort     O(n)         O(n^2)       O(n^2)       O(1)     250,000
Insertion sort  O(n)         O(n^2)       O(n^2)       O(1)     122,500
Merge sort      O(n log n)   O(n log n)   O(n log n)   O(n)     4,483
Quick sort      O(n log n)   O(n log n)   O(n^2)       O(log n) 4,483

Recommendation: Quick sort - best average performance on data this size and it
sorts in place. Pick merge sort instead if you need a guaranteed O(n log n)
worst case or a stable sort.
```

Choosing option 2 and an algorithm produces a sorted output file next to the
input (e.g. `sample-data.sorted.txt`, one number per line) and prints the time
taken:

```
Sorted 500 numbers with quick sort in 84.3 microseconds
Result written to sample-data.sorted.txt
```

## How the analysis works

The analyser measures two cheap properties of the loaded data:

- **n** — the number of elements
- **pre-sortedness** — the fraction of neighbouring pairs already in ascending
  order (≈50% for random data, 100% for sorted data)

From these it estimates operation counts (the dominant term of each
algorithm's average case) and picks a recommendation:

- tiny datasets (n ≤ 64) → **insertion sort**, since low constant overhead
  beats asymptotic complexity at this scale
- nearly sorted data (≥95% pre-sorted) → **insertion sort**, which runs close
  to O(n) on such input
- everything else → **quick sort**, with merge sort suggested when a
  guaranteed worst case or stability matters

These are estimates, not measurements — option 2 is there so you can verify
them against real timings.

## Project structure

```
SortLab.java                  entry point: file parsing, menu loop, output writing, timing
Sorts.java                    the four sorting algorithm implementations
Analyzer.java                 dataset analysis, complexity table, recommendation logic
test/SortsTest.java           JUnit 5 unit tests for all four sorts
sample-data.txt               500 random integers to play with
sample-data-large.txt         150,000 random integers (useful for timing comparisons)
.github/workflows/ci.yml      GitHub Actions CI: compile, unit tests, integration tests
```

## Notes

- The original array is never modified; each sort runs on a copy, so you can
  benchmark several algorithms on the same data in one session.
- Timing covers only the sort itself, not file I/O.
- For very large datasets the recursive merge/quick sorts may need a larger
  stack (`java -Xss8m SortLab big-file.txt`).

## License

MIT — do whatever you like with it.
