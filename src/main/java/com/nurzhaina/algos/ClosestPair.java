package com.nurzhaina.algos;

import java.util.*;

public class ClosestPair {

    public double findClosest(Point[] points) {
        Point[] pointsSortedByX = points.clone();
        Arrays.sort(pointsSortedByX, Comparator.comparingDouble(p -> p.x));

        Point[] pointsSortedByY = points.clone();
        Arrays.sort(pointsSortedByY, Comparator.comparingDouble(p -> p.y));

        return closest(pointsSortedByX, pointsSortedByY);
    }

    private double closest(Point[] px, Point[] py) {
        int n = px.length;

        if (n <= 3) {
            return bruteForce(px);
        }

        int mid = n / 2;
        Point midPoint = px[mid];

        Point[] Qx = Arrays.copyOfRange(px, 0, mid);
        Point[] Rx = Arrays.copyOfRange(px, mid, n);

        List<Point> QyList = new ArrayList<>();
        List<Point> RyList = new ArrayList<>();

        for (Point p : py) {
            if (p.x <= midPoint.x) {
                QyList.add(p);
            } else {
                RyList.add(p);
            }
        }

        double dl = closest(Qx, QyList.toArray(new Point[0]));
        double dr = closest(Rx, RyList.toArray(new Point[0]));
        double d = Math.min(dl, dr);

        // проверка полосы
        List<Point> strip = new ArrayList<>();
        for (Point p : py) {
            if (Math.abs(p.x - midPoint.x) < d) {
                strip.add(p);
            }
        }

        return Math.min(d, stripClosest(strip, d));
    }

    private double bruteForce(Point[] points) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                min = Math.min(min, dist(points[i], points[j]));
            }
        }
        return min;
    }

    private double stripClosest(List<Point> strip, double d) {
        double min = d;
        int n = strip.size();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && (strip.get(j).y - strip.get(i).y) < min; j++) {
                min = Math.min(min, dist(strip.get(i), strip.get(j)));
            }
        }
        return min;
    }

    private double dist(Point p1, Point p2) {
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
