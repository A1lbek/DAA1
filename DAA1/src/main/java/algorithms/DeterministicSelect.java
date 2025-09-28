package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import util.ArrayUtils;

import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] a, int lo, int hi, int k, Metrics metrics, RecursionTracker tracker) {
        if (a == null || lo > hi || k < lo || k > hi)
            throw new IllegalArgumentException("Invalid arguments to select");
        tracker.reset();
        return selectInner(a, lo, hi, k, metrics, tracker);
    }

    public static int select(int[] arr, int k) {
        return select(arr, 0, arr.length - 1, k, new metrics.Metrics(), new metrics.RecursionTracker());
    }

    private static int selectInner(int[] a, int lo, int hi, int k, Metrics metrics, RecursionTracker tracker) {
        tracker.enter();
        try {
            while (true) {
                if (lo == hi) return a[lo];

                int n = hi - lo + 1;
                if (n <= 10) {
                    Arrays.sort(a, lo, hi + 1);
                    return a[k];
                }

                int pivot = medianOfMedians(a, lo, hi, metrics);

                int pivotIndex = partitionAroundPivotValue(a, lo, hi, pivot, metrics);

                if (k == pivotIndex) return a[k];
                else if (k < pivotIndex) {
                    hi = pivotIndex - 1;
                    tracker.enter();
                } else {
                    lo = pivotIndex + 1;
                    tracker.enter();
                }
            }
        }
        finally {
            tracker.exit();
        }
    }

    private static int partitionAroundPivotValue(int[] a, int lo, int hi, int pivotValue, Metrics metrics) {
        int i = lo;
        int lt = lo;
        int gt = hi;
        while (i <= gt) {
            metrics.incrementComparisons();
            if (a[i] < pivotValue) {
                ArrayUtils.swap(a, lt++, i++);
            } else if (a[i] > pivotValue) {
                ArrayUtils.swap(a, i, gt--);
            } else {
                i++;
            }
        }

        return lt;
    }

    private static int medianOfMedians(int[] a, int lo, int hi, Metrics metrics) {
        int n = hi - lo + 1;
        int numGroups = (n + 4) / 5;
        int[] medians = new int[numGroups];
        for (int i = 0; i < numGroups; i++) {
            int groupLo = lo + i * 5;
            int groupHi = Math.min(groupLo + 4, hi);
            Arrays.sort(a, groupLo, groupHi + 1);
            medians[i] = a[groupLo + (groupHi - groupLo) / 2];
            metrics.incrementAllocations();
        }

        if (medians.length == 1) return medians[0];
        return selectMedianOfArray(medians, 0, medians.length - 1, medians.length / 2, metrics);
    }

    private static int selectMedianOfArray(int[] arr, int lo, int hi, int k, Metrics metrics) {
        Arrays.sort(arr, lo, hi + 1);
        return arr[k];
    }
}
