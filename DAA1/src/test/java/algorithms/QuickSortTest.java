package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import org.junit.jupiter.api.Test;
import util.ArrayUtils;

import static org.junit.jupiter.api.Assertions.*;

public class QuickSortTest {

    @Test
    void testSortSmallArray() {
        int[] arr = {10, 7, 8, 9, 1, 5};
        Metrics m = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        QuickSort.sort(arr, m, tracker);
        assertTrue(ArrayUtils.isSorted(arr));
    }

    @Test
    void testRandomArray() {
        int[] arr = ArrayUtils.randomArray(200, 10000);
        Metrics m = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        QuickSort.sort(arr, m, tracker);
        assertTrue(ArrayUtils.isSorted(arr));
        assertTrue(tracker.getMaxDepth() <= 2 * (int) (Math.log(arr.length) / Math.log(2)) + 10);
    }
}
