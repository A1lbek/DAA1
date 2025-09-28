package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import util.ArrayUtils;

import java.util.Random;

public class QuickSort {
    private final RecursionTracker tracker;

    public QuickSort(RecursionTracker tracker) {
        this.tracker = tracker;
    }

    public QuickSort() {
        this(new RecursionTracker());
    }

    private static final Random RNG = new Random();

    public void sort(int[] arr) {
        sort(arr, new metrics.Metrics(), new metrics.RecursionTracker());
    }

    public static void sort(int[] a, Metrics metrics, RecursionTracker tracker) {
        if (a == null || a.length <= 1) return;
        tracker.reset();
        shuffle(a);
        sortLoop(a, 0, a.length - 1, metrics, tracker);
    }

    private static void sortLoop(int[] a, int lo, int hi, Metrics metrics, RecursionTracker tracker) {
        while (lo < hi) {
            int p = partition(a, lo, hi, metrics);
            int leftSize = p - lo;
            int rightSize = hi - p;

            if (leftSize < rightSize) {
                tracker.enter();
                try {
                    sortLoop(a, lo, p - 1, metrics, tracker);
                } finally {
                    tracker.exit();
                }
                lo = p + 1;
            } else {
                tracker.enter();
                try {
                    sortLoop(a, p + 1, hi, metrics, tracker);
                } finally {
                    tracker.exit();
                }
                hi = p - 1;
            }
        }
    }

    private static int partition(int[] a, int lo, int hi, Metrics metrics) {
        int pivotIndex = lo + RNG.nextInt(hi - lo + 1);
        ArrayUtils.swap(a, lo, pivotIndex);
        int pivot = a[lo];

        int i = lo + 1;
        int j = hi;
        while (true) {
            while (i <= hi) {
                metrics.incrementComparisons();
                if (a[i] >= pivot) break;
                i++;
            }
            while (j >= lo + 1) {
                metrics.incrementComparisons();
                if (a[j] <= pivot) break;
                j--;
            }
            if (i >= j) break;
            ArrayUtils.swap(a, i, j);
            i++; j--;
        }
        ArrayUtils.swap(a, lo, j);
        return j;
    }

    private static void shuffle(int[] a) {
        ArrayUtils.shuffle(a);
    }
}
