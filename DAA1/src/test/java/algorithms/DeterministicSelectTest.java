package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class DeterministicSelectTest {

    @Test
    void testSelectCorrectness() {
        int[] arr = {9, 3, 7, 1, 4, 2};
        int k = 2;
        Metrics m = new Metrics();
        RecursionTracker tracker = new RecursionTracker();

        int result = DeterministicSelect.select(arr.clone(), 0, arr.length - 1, k, m, tracker);
        Arrays.sort(arr);
        assertEquals(arr[k], result);
    }

    @Test
    void testRandomArrays() {
        Random rand = new Random();
        for (int n = 10; n < 100; n += 10) {
            int[] arr = rand.ints(n, 0, 1000).toArray();
            int k = rand.nextInt(n);
            Metrics m = new Metrics();
            RecursionTracker tracker = new RecursionTracker();

            int result = DeterministicSelect.select(arr.clone(), 0, arr.length - 1, k, m, tracker);
            Arrays.sort(arr);
            assertEquals(arr[k], result);
        }
    }
}
