import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class SortsTest {

    // ---- fixtures ----

    private static final long[] EMPTY    = {};
    private static final long[] ONE      = {7};
    private static final long[] SORTED   = {1, 2, 3, 4, 5};
    private static final long[] REVERSED = {5, 4, 3, 2, 1};
    private static final long[] RANDOM   = {7, -3, 0, 15, 8, -1, 42, 4, 100, 2};
    private static final long[] DUPES    = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
    private static final long[] ALL_SAME = {5, 5, 5, 5, 5};
    private static final long[] TWO_DESC = {9, 1};

    private static long[] copy(long[] src) { return Arrays.copyOf(src, src.length); }

    private static boolean ascending(long[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }

    // ---- bubble sort ----

    @Test void bubble_empty()    { long[] a = copy(EMPTY);    Sorts.bubbleSort(a); assertTrue(ascending(a)); }
    @Test void bubble_one()      { long[] a = copy(ONE);      Sorts.bubbleSort(a); assertTrue(ascending(a)); }
    @Test void bubble_sorted()   { long[] a = copy(SORTED);   Sorts.bubbleSort(a); assertArrayEquals(SORTED, a); }
    @Test void bubble_reversed() { long[] a = copy(REVERSED); Sorts.bubbleSort(a); assertTrue(ascending(a)); }
    @Test void bubble_random()   { long[] a = copy(RANDOM);   Sorts.bubbleSort(a); assertTrue(ascending(a)); }
    @Test void bubble_dupes()    { long[] a = copy(DUPES);    Sorts.bubbleSort(a); assertTrue(ascending(a)); }
    @Test void bubble_allSame()  { long[] a = copy(ALL_SAME); Sorts.bubbleSort(a); assertArrayEquals(ALL_SAME, a); }
    @Test void bubble_twoDesc()  { long[] a = copy(TWO_DESC); Sorts.bubbleSort(a); assertTrue(ascending(a)); }

    // ---- insertion sort ----

    @Test void insertion_empty()    { long[] a = copy(EMPTY);    Sorts.insertionSort(a); assertTrue(ascending(a)); }
    @Test void insertion_one()      { long[] a = copy(ONE);      Sorts.insertionSort(a); assertTrue(ascending(a)); }
    @Test void insertion_sorted()   { long[] a = copy(SORTED);   Sorts.insertionSort(a); assertArrayEquals(SORTED, a); }
    @Test void insertion_reversed() { long[] a = copy(REVERSED); Sorts.insertionSort(a); assertTrue(ascending(a)); }
    @Test void insertion_random()   { long[] a = copy(RANDOM);   Sorts.insertionSort(a); assertTrue(ascending(a)); }
    @Test void insertion_dupes()    { long[] a = copy(DUPES);    Sorts.insertionSort(a); assertTrue(ascending(a)); }
    @Test void insertion_allSame()  { long[] a = copy(ALL_SAME); Sorts.insertionSort(a); assertArrayEquals(ALL_SAME, a); }
    @Test void insertion_twoDesc()  { long[] a = copy(TWO_DESC); Sorts.insertionSort(a); assertTrue(ascending(a)); }

    // ---- merge sort ----

    @Test void merge_empty()    { long[] a = copy(EMPTY);    Sorts.mergeSort(a); assertTrue(ascending(a)); }
    @Test void merge_one()      { long[] a = copy(ONE);      Sorts.mergeSort(a); assertTrue(ascending(a)); }
    @Test void merge_sorted()   { long[] a = copy(SORTED);   Sorts.mergeSort(a); assertArrayEquals(SORTED, a); }
    @Test void merge_reversed() { long[] a = copy(REVERSED); Sorts.mergeSort(a); assertTrue(ascending(a)); }
    @Test void merge_random()   { long[] a = copy(RANDOM);   Sorts.mergeSort(a); assertTrue(ascending(a)); }
    @Test void merge_dupes()    { long[] a = copy(DUPES);    Sorts.mergeSort(a); assertTrue(ascending(a)); }
    @Test void merge_allSame()  { long[] a = copy(ALL_SAME); Sorts.mergeSort(a); assertArrayEquals(ALL_SAME, a); }
    @Test void merge_twoDesc()  { long[] a = copy(TWO_DESC); Sorts.mergeSort(a); assertTrue(ascending(a)); }

    // ---- quick sort ----

    @Test void quick_empty()    { long[] a = copy(EMPTY);    Sorts.quickSort(a); assertTrue(ascending(a)); }
    @Test void quick_one()      { long[] a = copy(ONE);      Sorts.quickSort(a); assertTrue(ascending(a)); }
    @Test void quick_sorted()   { long[] a = copy(SORTED);   Sorts.quickSort(a); assertArrayEquals(SORTED, a); }
    @Test void quick_reversed() { long[] a = copy(REVERSED); Sorts.quickSort(a); assertTrue(ascending(a)); }
    @Test void quick_random()   { long[] a = copy(RANDOM);   Sorts.quickSort(a); assertTrue(ascending(a)); }
    @Test void quick_dupes()    { long[] a = copy(DUPES);    Sorts.quickSort(a); assertTrue(ascending(a)); }
    @Test void quick_allSame()  { long[] a = copy(ALL_SAME); Sorts.quickSort(a); assertArrayEquals(ALL_SAME, a); }
    @Test void quick_twoDesc()  { long[] a = copy(TWO_DESC); Sorts.quickSort(a); assertTrue(ascending(a)); }

    // ---- all four algorithms must agree with Arrays.sort as an oracle ----

    @Test
    void allSortsMatchJavaSortOracle() {
        long[] input    = {9, 1, 7, 3, 5, 2, 8, 4, 6, 0, -1, 10, -5, Long.MIN_VALUE, Long.MAX_VALUE};
        long[] expected = copy(input);
        Arrays.sort(expected);

        long[] bubble    = copy(input); Sorts.bubbleSort(bubble);
        long[] insertion = copy(input); Sorts.insertionSort(insertion);
        long[] merge     = copy(input); Sorts.mergeSort(merge);
        long[] quick     = copy(input); Sorts.quickSort(quick);

        assertArrayEquals(expected, bubble,    "bubble");
        assertArrayEquals(expected, insertion, "insertion");
        assertArrayEquals(expected, merge,     "merge");
        assertArrayEquals(expected, quick,     "quick");
    }
}
