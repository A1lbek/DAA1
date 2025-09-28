package benchmarks;

import algorithms.MergeSort;
import algorithms.QuickSort;
import metrics.Metrics;
import metrics.RecursionTracker;
import util.ArrayUtils;

public class SortingBenchmark {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000};

        for (int n : sizes) {
            int[] arr1 = ArrayUtils.randomArray(n, n * 10);
            int[] arr2 = arr1.clone();

            Metrics m1 = new Metrics();
            RecursionTracker t1 = new RecursionTracker();
            MergeSort.sort(arr1, m1, t1);
            System.out.printf("MergeSort n=%d → comparisons=%d depth=%d\n", n, m1.getComparisons(), t1.getMaxDepth());

            Metrics m2 = new Metrics();
            RecursionTracker t2 = new RecursionTracker();
            QuickSort.sort(arr2, m2, t2);
            System.out.printf("QuickSort n=%d → comparisons=%d depth=%d\n", n, m2.getComparisons(), t2.getMaxDepth());
        }
    }
}
