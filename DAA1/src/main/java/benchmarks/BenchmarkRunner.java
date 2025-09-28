package benchmarks;

import algorithms.*;
import metrics.*;
import util.ArrayUtils;

import java.io.FileWriter;
import java.io.IOException;

public class BenchmarkRunner {

    private static final int[] SIZES = {100, 1000, 5000, 10000};

    public static void main(String[] args) throws IOException {
        try (FileWriter writer = new FileWriter("src/main/java/results/results.csv")) {
            writer.write("algorithm,n,time(ms),comparisons,allocations,depth\n");

            for (int n : SIZES) {
                int[] arr = ArrayUtils.randomArray(n, n * 10);

                benchmarkMergeSort(arr.clone(), writer);
                benchmarkQuickSort(arr.clone(), writer);
                benchmarkDeterministicSelect(arr.clone(), writer);
                benchmarkClosestPair(n, writer); // for points
            }
        }
        System.out.println("✅ Results saved to results/results.csv");
    }

    private static void benchmarkMergeSort(int[] arr, FileWriter writer) throws IOException {
        Metrics metrics = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        long start = System.currentTimeMillis();
        MergeSort.sort(arr, metrics, tracker);
        long end = System.currentTimeMillis();

        writer.write(String.format("MergeSort,%d,%d,%d,%d,%d\n",
                arr.length, (end - start), metrics.getComparisons(),
                metrics.getAllocations(), tracker.getMaxDepth()));
    }

    private static void benchmarkQuickSort(int[] arr, FileWriter writer) throws IOException {
        Metrics metrics = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        long start = System.currentTimeMillis();
        QuickSort.sort(arr, metrics, tracker);
        long end = System.currentTimeMillis();

        writer.write(String.format("QuickSort,%d,%d,%d,%d,%d\n",
                arr.length, (end - start), metrics.getComparisons(),
                metrics.getAllocations(), tracker.getMaxDepth()));
    }

    private static void benchmarkDeterministicSelect(int[] arr, FileWriter writer) throws IOException {
        Metrics metrics = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        int k = arr.length / 2;
        long start = System.currentTimeMillis();
        int val = DeterministicSelect.select(arr, 0, arr.length - 1, k, metrics, tracker);
        long end = System.currentTimeMillis();

        writer.write(String.format("DeterministicSelect,%d,%d,%d,%d,%d\n",
                arr.length, (end - start), metrics.getComparisons(),
                metrics.getAllocations(), tracker.getMaxDepth()));
    }

    private static void benchmarkClosestPair(int n, FileWriter writer) throws IOException {
        Metrics metrics = new Metrics();
        long start = System.currentTimeMillis();
        ClosestPair.run(n, metrics);
        long end = System.currentTimeMillis();

        writer.write(String.format("ClosestPair,%d,%d,%d,%d,%d\n",
                n, (end - start), metrics.getComparisons(),
                metrics.getAllocations(), 0));
    }
}
