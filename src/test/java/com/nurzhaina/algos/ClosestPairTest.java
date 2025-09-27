package com.nurzhaina.algos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    void testSimple() {
        Point[] points = {
                new Point(2, 3),
                new Point(12, 30),
                new Point(40, 50),
                new Point(5, 1),
                new Point(12, 10),
                new Point(3, 4)
        };

        ClosestPair cp = new ClosestPair();
        double result = cp.findClosest(points);

        assertEquals(Math.sqrt(2), result, 1e-6); // ближайшие (2,3) и (3,4)
    }

    @Test
    void testTwoPoints() {
        Point[] points = {
                new Point(0, 0),
                new Point(3, 4)
        };

        ClosestPair cp = new ClosestPair();
        double result = cp.findClosest(points);

        assertEquals(5.0, result, 1e-6);
    }
}
