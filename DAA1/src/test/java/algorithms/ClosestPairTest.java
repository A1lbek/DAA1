package algorithms;

import metrics.Metrics;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    void testSmallSet() {
        ClosestPair.Point[] pts = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 1),
                new ClosestPair.Point(2, 2),
                new ClosestPair.Point(5, 5)
        };
        Metrics m = new Metrics();
        ClosestPair.Result res = ClosestPair.closestPair(pts, m, new metrics.RecursionTracker());
        assertEquals(Math.sqrt(2), res.dist, 1e-9);
    }

    @Test
    void testRandomPoints() {
        Metrics m = new Metrics();
        ClosestPair.Result res = ClosestPair.run(100, m);
        assertNotNull(res);
        assertTrue(res.dist > 0);
    }
}
