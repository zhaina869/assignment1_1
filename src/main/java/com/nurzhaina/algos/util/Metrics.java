package com.nurzhaina.algos.util;

public class Metrics {
    public long comparisons = 0;
    public long swaps = 0;
    public long allocations = 0;
    public int maxDepth = 0;

    private int currentDepth = 0;

    public void compare() { comparisons++; }
    public void swap() { swaps++; }
    public void alloc() { allocations++; }

    public void enter() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }

    public void exit() { currentDepth--; }

    public void reset() {
        comparisons = swaps = allocations = 0;
        maxDepth = 0;
        currentDepth = 0;
    }
}
