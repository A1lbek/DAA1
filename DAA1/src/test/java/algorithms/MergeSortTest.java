package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import org.junit.jupiter.api.Test;
import util.ArrayUtils;

import static org.junit.jupiter.api.Assertions.*;

public class MergeSortTest {

    @Test
    void testSortSmallArray() {
        int[] arr = {5, 2, 4, 1, 3};
        Metrics m = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        MergeSort.sort(arr, m, tracker);
        assertTrue(ArrayUtils.isSorted(arr));
    }

    @Test
    void testRandomArray() {
        int[] arr = ArrayUtils.randomArray(100, 1000);
        Metrics m = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        MergeSort.sort(arr, m, tracker);
        assertTrue(ArrayUtils.isSorted(arr));
    }
}
