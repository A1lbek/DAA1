package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import util.ArrayUtils;

/**
 * MergeSort with reusable auxiliary buffer and insertion cutoff.
 * Usage: MergeSort.sort(a, metrics, tracker);
 */
public class MergeSort {
    private final RecursionTracker tracker;

    public MergeSort(RecursionTracker tracker) {
        this.tracker = tracker;
    }

    public MergeSort() {
        this(new RecursionTracker());
    }

    private static final int CUTOFF = 16;

    public void sort(int[] arr) {
        sort(arr, new metrics.Metrics(), new metrics.RecursionTracker());
    }


    public static void sort(int[] a, Metrics metrics, RecursionTracker tracker) {
        if (a == null || a.length <= 1) return;
        tracker.reset();
        int[] aux = new int[a.length];
        sort(a, aux, 0, a.length - 1, metrics, tracker, 0);
    }

    private static void sort(int[] a, int[] aux, int lo, int hi,
                             Metrics metrics, RecursionTracker tracker, int depth) {
        tracker.enter();
        try {
            if (hi - lo + 1 <= CUTOFF) {
                insertionSort(a, lo, hi, metrics);
                return;
            }
            int mid = lo + (hi - lo) / 2;
            sort(a, aux, lo, mid, metrics, tracker, depth + 1);
            sort(a, aux, mid + 1, hi, metrics, tracker, depth + 1);

            metrics.incrementComparisons();
            if (a[mid] <= a[mid + 1]) return;

            merge(a, aux, lo, mid, hi, metrics);
        } finally {
            tracker.exit();
        }
    }

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi, Metrics metrics) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);
        metrics.incrementAllocations();

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                a[k] = aux[j++];
            } else if (j > hi) {
                a[k] = aux[i++];
            } else {
                metrics.incrementComparisons();
                if (aux[j] < aux[i]) a[k] = aux[j++];
                else a[k] = aux[i++];
            }
        }
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics metrics) {
        for (int i = lo + 1; i <= hi; i++) {
            int val = a[i];
            int j = i - 1;
            while (j >= lo) {
                metrics.incrementComparisons();
                if (a[j] <= val) break;
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = val;
        }
    }
}
