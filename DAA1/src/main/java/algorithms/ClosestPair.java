package algorithms;

import metrics.Metrics;
import metrics.RecursionTracker;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class ClosestPair {

    public static class Point {
        public final double x;
        public final double y;

        public Point(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }

    public static class Result {
        public final double dist;
        public final Point p1;
        public final Point p2;

        public Result(double dist, Point p1, Point p2) {
            this.dist = dist;
            this.p1 = p1;
            this.p2 = p2;
        }
    }

    public static Point[] randomPoints(int n) {
        Random rand = new Random();
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            pts[i] = new Point(rand.nextDouble(), rand.nextDouble());
        }
        return pts;
    }

    public static Result closestPair(Point[] points, Metrics metrics, RecursionTracker tracker) {
        Point[] ptsSortedX = points.clone();
        Arrays.sort(ptsSortedX, Comparator.comparingDouble(p -> p.x));

        Point[] ptsSortedY = points.clone();
        Arrays.sort(ptsSortedY, Comparator.comparingDouble(p -> p.y));

        tracker.enter();
        Result res = closestRecursive(ptsSortedX, ptsSortedY, metrics, tracker);
        tracker.exit();
        return res;
    }

    private static Result closestRecursive(Point[] ptsX, Point[] ptsY,
                                           Metrics metrics, RecursionTracker tracker) {
        int n = ptsX.length;

        if (n <= 3) {
            return bruteForce(ptsX, metrics);
        }

        int mid = n / 2;
        Point midPoint = ptsX[mid];

        Point[] leftX = Arrays.copyOfRange(ptsX, 0, mid);
        Point[] rightX = Arrays.copyOfRange(ptsX, mid, n);

        Point[] leftY = new Point[mid];
        Point[] rightY = new Point[n - mid];
        int li = 0, ri = 0;
        for (Point p : ptsY) {
            if (p.x <= midPoint.x && li < mid) {
                leftY[li++] = p;
            } else {
                rightY[ri++] = p;
            }
        }

        tracker.enter();
        Result leftRes = closestRecursive(leftX, leftY, metrics, tracker);
        tracker.exit();

        tracker.enter();
        Result rightRes = closestRecursive(rightX, rightY, metrics, tracker);
        tracker.exit();

        Result best = (leftRes.dist < rightRes.dist) ? leftRes : rightRes;
        double d = best.dist;

        Point[] strip = new Point[n];
        int stripCount = 0;
        for (Point p : ptsY) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip[stripCount++] = p;
            }
        }

        Result stripRes = stripClosest(Arrays.copyOf(strip, stripCount), d, metrics);

        return (stripRes != null && stripRes.dist < best.dist) ? stripRes : best;
    }

    private static Result bruteForce(Point[] pts, Metrics metrics) {
        double minDist = Double.POSITIVE_INFINITY;
        Point p1 = null, p2 = null;
        for (int i = 0; i < pts.length; i++) {
            for (int j = i + 1; j < pts.length; j++) {
                double d = dist(pts[i], pts[j], metrics);
                if (d < minDist) {
                    minDist = d;
                    p1 = pts[i];
                    p2 = pts[j];
                }
            }
        }
        return new Result(minDist, p1, p2);
    }

    private static Result stripClosest(Point[] strip, double d, Metrics metrics) {
        double minDist = d;
        Point p1 = null, p2 = null;

        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < minDist; j++) {
                double dist = dist(strip[i], strip[j], metrics);
                if (dist < minDist) {
                    minDist = dist;
                    p1 = strip[i];
                    p2 = strip[j];
                }
            }
        }

        return (p1 != null) ? new Result(minDist, p1, p2) : null;
    }

    private static double dist(Point a, Point b, Metrics metrics) {
        metrics.incrementComparisons();
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static Result run(int n, Metrics metrics) {
        RecursionTracker tracker = new RecursionTracker();
        Point[] pts = randomPoints(n);
        return closestPair(pts, metrics, tracker);
    }
}
