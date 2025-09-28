Divide and Conquer Algorithms
Done by: Albek Gusmanov

Architecture notes
The project implements MergeSort, QuickSort, and DeterministicSelect using safe recursion patterns.
•	Recursion depth is tracked by the RecursionTracker class, which increments depth counters upon entering recursive calls and resets them after experiments.
•	Allocations and comparisons are counted by the Metrics class to estimate the practical cost beyond asymptotic complexity.
•	The codebase follows a modular architecture: algorithms are separated from metrics, utilities, CLI, and benchmarks, ensuring reusability and clean layering.
This modular architecture ensures that metrics are decoupled from algorithms and can be reused or extended for future experiments.

Recurrence Analysis
1. MergeSort
Recurrence: T(n) = 2T(n/2) + Θ(n)
Master Theorem: Case 2 (a=2, b=2, f(n)=Θ(n))
Solution: T(n) = Θ(n log n)
2. QuickSort
Expected Recurrence: T(n) = T(n/2) + T(n/2) + Θ(n) = 2T(n/2) + Θ(n)
Akra-Bazzi Intuition: Randomized pivot gives balanced splits in expectation
Solution: E[T(n)] = Θ(n log n)
3. Deterministic Select
Recurrence: T(n) ≤ T(n/5) + T(7n/10) + Θ(n)
Akra-Bazzi Intuition: p satisfies (1/5)^p + (7/10)^p = 1 ⇒ p < 1
Solution: T(n) = Θ(n)
4. Closest Pair
Recurrence: T(n) = 2T(n/2) + Θ(n)
Master Theorem: Case 2 (a=2, b=2, f(n)=Θ(n))
Solution: T(n) = Θ(n log n)

Performance Measurements
How to Compile and Run
# Compile
javac cli/ExperimentRunner.java algorithms/*.java metrics/*.java

# Run experiments
java cli.ExperimentRunner 10000 results/results.csv
Expected Results
•	MergeSort: Stable (\Theta(n \log n)), moderate constant factors.
•	QuickSort: Faster (\Theta(n \log n)) with better cache locality.
•	Deterministic Select: (\Theta(n)) but higher constants.
•	Closest Pair: (\Theta(n \log n)), strip step adds overhead.

Benchmarking with JMH
Run microbenchmarks for comparison between Select and Sort:
# Package project
mvn clean package

# Run all benchmarks
java -jar target/benchmarks.jar

# Run specific benchmark
mvn exec:java -Dexec.mainClass="org.openjdk.jmh.Main" -Dexec.args="SelectVsSortBenchmark"

Plots
Time vs n:
•	MergeSort and QuickSort grow close to (n \log n).
•	DeterministicSelect grows linearly but starts higher due to constant-factor overhead.
Depth vs n:
•	MergeSort depth follows (\log n).
•	QuickSort depth depends on pivot quality (expected (\log n), worst-case (n)).
•	DeterministicSelect depth is bounded and significantly smaller than full recursion trees.
Constant-factor effects:
•	Caching benefits MergeSort (sequential memory access).
•	QuickSort may trigger more cache misses but often wins on practical inputs.
•	Java’s Garbage Collector (GC) introduces noise in timing, especially for large (n).

Analysis and Results
Theoretical Analysis
•	MergeSort: (\Theta(n \log n)) (Master, Case 2).
•	QuickSort: Expected (\Theta(n \log n)), worst-case (\Theta(n^2)).
•	Deterministic Select: (\Theta(n)) (Akra–Bazzi).
•	Closest Pair: (\Theta(n \log n)).
Experimental Workflow
# Clean build
mvn clean compile

# Generate data
mvn exec:java "-Dexec.mainClass=cli.ExperimentRunner" "-Dexec.args=1000 results/results.csv"

# Generate plots
mvn exec:java "-Dexec.mainClass=plot.PlotGenerator" "-Dexec.args=results/results.csv"

Summary
Alignment/Mismatch between theory and measurements:
•	The observed running times align well with the theoretical asymptotics: 
o	MergeSort and QuickSort scale as (n \log n).
o	DeterministicSelect grows linearly, though slower for small (n).
•	Recursion depth measurements confirm expected logarithmic growth for MergeSort and QuickSort (average case).

The experiments illustrate the importance of both asymptotic analysis and empirical benchmarking, highlighting cases where theory matches practice and where implementation details (cache, pivot choice, GC) dominate.

