package benchmarks;

import algorithms.ClosestPair;
import metrics.Metrics;
import metrics.RecursionTracker;
import util.FileUtils;

import java.util.Locale;

public class ClosestPairBenchmark {

    private int lastDepth = 0;
    private long lastTimeMs = 0;

    private final String csvFile = "closest_pair.csv";

    public void run(int n) {
        try {
            FileUtils.appendToFile(csvFile, "n,closest_distance_ms,time_ms,comparisons,depth");

            Metrics metrics = new Metrics();
            RecursionTracker tracker = new RecursionTracker();

            long start = System.currentTimeMillis();
            algorithms.ClosestPair.Point[] pts = algorithms.ClosestPair.randomPoints(n);
            algorithms.ClosestPair.Result res = algorithms.ClosestPair.closestPair(pts, metrics, tracker);
            long end = System.currentTimeMillis();

            lastTimeMs = end - start;
            lastDepth = tracker.getMaxDepth();

            String line = String.format(Locale.ROOT, "%d,%.9f,%d,%d,%d",
                    n,
                    res == null ? Double.NaN : res.dist,
                    lastTimeMs,
                    metrics.getComparisons(),
                    lastDepth);
            FileUtils.appendToFile(csvFile, line);

            System.out.printf("ClosestPair n=%d | dist=%.9f | time=%d ms | comparisons=%d | depth=%d%n",
                    n,
                    (res == null ? Double.NaN : res.dist),
                    lastTimeMs,
                    metrics.getComparisons(),
                    lastDepth);

        } catch (Exception ex) {
            System.err.println("Error in ClosestPairBenchmark.run: " + ex.getMessage());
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
