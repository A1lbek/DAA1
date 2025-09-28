package cli;

import benchmarks.ClosestPairBenchmark;
import benchmarks.SelectVsSortBenchmark;
import util.FileUtils;

/**
 * Runs algorithm experiments and benchmarks,
 * saving results both to console and to results/ directory.
 */
public class ExperimentRunner {
    private final int n;

    public ExperimentRunner(int n) {
        this.n = n;
    }

    public void runAll() {
        System.out.println("=== Running experiments with n=" + n + " ===");

        long start, end, time;
        int depth;

        // Benchmark 1: Selection vs Sorting
        SelectVsSortBenchmark benchmark1 = new SelectVsSortBenchmark();
        start = System.currentTimeMillis();
        benchmark1.run(n);
        end = System.currentTimeMillis();
        time = end - start;
        depth = benchmark1.getLastDepth();

        System.out.println("[Benchmark] Select vs Sort took " + time + " ms, depth=" + depth);
        FileUtils.appendToFile("benchmark_results.txt", "Select vs Sort took " + time + " ms, depth=" + depth);
        FileUtils.appendToFile("results.csv", n + "," + time + "," + depth);

        // Benchmark 2: Closest Pair of Points
        ClosestPairBenchmark benchmark2 = new ClosestPairBenchmark();
        start = System.currentTimeMillis();
        benchmark2.run(n / 10);
        end = System.currentTimeMillis();
        time = end - start;
        depth = benchmark2.getLastDepth();

        System.out.println("[Benchmark] Closest Pair took " + time + " ms, depth=" + depth);
        FileUtils.appendToFile("benchmark_results.txt", "Closest Pair took " + time + " ms, depth=" + depth);
        FileUtils.appendToFile("results.csv", n + "," + time + "," + depth);
    }
}
