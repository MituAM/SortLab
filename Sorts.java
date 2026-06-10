import java.util.concurrent.ThreadLocalRandom;

/**
 * Classic sorting algorithms, all working in-place on long arrays.
 * Each method sorts the whole array in ascending order.
 */
public class Sorts {

    /**
     * Bubble sort - repeatedly swaps adjacent elements that are out of
     * order. The 'swapped' flag lets us stop early if a full pass made
     * no changes, which makes it O(n) on already-sorted input.
     */
    public static void bubbleSort(long[] data) {
        for (int pass = 0; pass < data.length - 1; pass++) {
            boolean swapped = false;
            // after each pass the largest remaining element has bubbled
            // to the end, so we can shrink the range we look at
            for (int i = 0; i < data.length - 1 - pass; i++) {
                if (data[i] > data[i + 1]) {
                    long temp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // the array is already sorted
            }
        }
    }

    /**
     * Insertion sort - grows a sorted region at the front of the array
     * by inserting one new element into it at a time. Very fast on
     * small or nearly-sorted data.
     */
    public static void insertionSort(long[] data) {
        for (int i = 1; i < data.length; i++) {
            long current = data[i];
            int j = i - 1;
            // shift larger elements one slot to the right
            while (j >= 0 && data[j] > current) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    /**
     * Merge sort - splits the array in half, sorts each half recursively
     * and merges the two sorted halves. Guaranteed O(n log n), but needs
     * a temporary array of the same size.
     */
    public static void mergeSort(long[] data) {
        long[] temp = new long[data.length];
        mergeSort(data, temp, 0, data.length - 1);
    }

    private static void mergeSort(long[] data, long[] temp, int left, int right) {
        if (left >= right) {
            return; // one element (or none) is trivially sorted
        }
        int middle = (left + right) / 2;
        mergeSort(data, temp, left, middle);
        mergeSort(data, temp, middle + 1, right);
        merge(data, temp, left, middle, right);
    }

    /** Merges the sorted ranges [left..middle] and [middle+1..right]. */
    private static void merge(long[] data, long[] temp, int left, int middle, int right) {
        // copy the range we are about to merge into the scratch array
        for (int i = left; i <= right; i++) {
            temp[i] = data[i];
        }

        int leftIndex = left;
        int rightIndex = middle + 1;
        int writeIndex = left;

        while (leftIndex <= middle && rightIndex <= right) {
            if (temp[leftIndex] <= temp[rightIndex]) {
                data[writeIndex++] = temp[leftIndex++];
            } else {
                data[writeIndex++] = temp[rightIndex++];
            }
        }
        // copy whatever is left of the left half; the right half's
        // leftovers are already in the correct place
        while (leftIndex <= middle) {
            data[writeIndex++] = temp[leftIndex++];
        }
    }

    /**
     * Quick sort - picks a pivot, partitions the array into elements
     * smaller and larger than the pivot, then recurses on both sides.
     * We pick the pivot at random so that already-sorted input does not
     * trigger the dreaded O(n^2) worst case.
     */
    public static void quickSort(long[] data) {
        quickSort(data, 0, data.length - 1);
    }

    private static void quickSort(long[] data, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(data, low, high);
        quickSort(data, low, pivotIndex - 1);
        quickSort(data, pivotIndex + 1, high);
    }

    /**
     * Lomuto partition with a random pivot. Returns the final resting
     * position of the pivot element.
     */
    private static int partition(long[] data, int low, int high) {
        // move a random element to the end and use it as the pivot
        int randomIndex = ThreadLocalRandom.current().nextInt(low, high + 1);
        swap(data, randomIndex, high);
        long pivot = data[high];

        int smallerEnd = low - 1; // last index of the "smaller than pivot" region
        for (int i = low; i < high; i++) {
            if (data[i] < pivot) {
                smallerEnd++;
                swap(data, smallerEnd, i);
            }
        }
        swap(data, smallerEnd + 1, high);
        return smallerEnd + 1;
    }

    private static void swap(long[] data, int a, int b) {
        long temp = data[a];
        data[a] = data[b];
        data[b] = temp;
    }
}
