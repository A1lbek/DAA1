package benchmarks;

import algorithms.DeterministicSelect;
import algorithms.MergeSort;
import algorithms.QuickSort;
import metrics.Metrics;
import metrics.RecursionTracker;
import util.ArrayUtils;
import util.FileUtils;

import java.util.Arrays;
import java.util.Random;

public class SelectVsSortBenchmark {

    private int lastDepth = 0;
    private long lastTimeMs = 0;

    private final String csvFile = "select_vs_sort.csv";

    public void run(int n) {
        try {
            FileUtils.appendToFile(csvFile, "n,k,select_time_ms,select_comparisons,select_depth,sort_time_ms,merge_comparisons,merge_depth,quick_comparisons,quick_depth");

            Random rnd = new Random();
            int[] base = ArrayUtils.randomArray(n, Math.max(10, n * 10));
            int[] arrForSelect = Arrays.copyOf(base, base.length);
            int[] arrForMerge = Arrays.copyOf(base, base.length);
            int[] arrForQuick = Arrays.copyOf(base, base.length);
            int k = rnd.nextInt(n);

            long totalStart = System.currentTimeMillis();

            Metrics mSel = new Metrics();
            RecursionTracker tSel = new RecursionTracker();
            long sSel = System.currentTimeMillis();
            int selValue = DeterministicSelect.select(arrForSelect, 0, arrForSelect.length - 1, k, mSel, tSel);
            long eSel = System.currentTimeMillis();

            // MergeSort
            Metrics mMerge = new Metrics();
            RecursionTracker tMerge = new RecursionTracker();
            long sMerge = System.currentTimeMillis();
            MergeSort.sort(arrForMerge, mMerge, tMerge);
            long eMerge = System.currentTimeMillis();

            // QuickSort
            Metrics mQuick = new Metrics();
            RecursionTracker tQuick = new RecursionTracker();
            long sQuick = System.currentTimeMillis();
            QuickSort.sort(arrForQuick, mQuick, tQuick);
            long eQuick = System.currentTimeMillis();

            long totalEnd = System.currentTimeMillis();
            lastTimeMs = totalEnd - totalStart;

            lastDepth = Math.max(tSel.getMaxDepth(), Math.max(tMerge.getMaxDepth(), tQuick.getMaxDepth()));

            String line = String.format("%d,%d,%d,%d,%d,%d,%d,%d,%d",
                    n,
                    k,
                    (eSel - sSel),
                    mSel.getComparisons(),
                    tSel.getMaxDepth(),
                    (eMerge - sMerge),
                    mMerge.getComparisons(),
                    tMerge.getMaxDepth(),
                    mQuick.getComparisons());

            FileUtils.appendToFile(csvFile, line + "," + tQuick.getMaxDepth());

            System.out.printf("SelectVsSort n=%d k=%d | select=%d (%d ms, comps=%d, depth=%d) | merge=%d ms (comps=%d, depth=%d) | quick=%d ms (comps=%d, depth=%d)%n",
                    n,
                    k,
                    selValue, (eSel - sSel), mSel.getComparisons(), tSel.getMaxDepth(),
                    (eMerge - sMerge), mMerge.getComparisons(), tMerge.getMaxDepth(),
                    (eQuick - sQuick), mQuick.getComparisons(), tQuick.getMaxDepth());

        } catch (Exception ex) {
            System.err.println("Error in SelectVsSortBenchmark.run: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public int getLastDepth() {
        return lastDepth;
    }

    public long getLastTimeMs() {
        return lastTimeMs;
    }
}
