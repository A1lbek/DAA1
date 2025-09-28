package metrics;

public class Metrics {
    private long comparisons;
    private long allocations;

    public void reset() {
        comparisons = 0;
        allocations = 0;
    }

    public void incrementComparisons() {
        comparisons++;
    }

    public void incrementAllocations() {
        allocations++;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getAllocations() {
        return allocations;
    }

    @Override
    public String toString() {
        return "Metrics{" +
                "comparisons=" + comparisons +
                ", allocations=" + allocations +
                '}';
    }
}
