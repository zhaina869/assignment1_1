package com.nurzhaina.algos;

import com.nurzhaina.algos.util.Metrics;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Benchmark {
    public static void main(String[] args) throws IOException {
        try (FileWriter fw = new FileWriter("results.csv")) {
            fw.write("algorithm,n,time_ns,comparisons,allocations,maxDepth\n");
            Random rnd = new Random();

            int[] sizes = {1000, 5000, 10000, 20000, 50000};

            for (int n : sizes) {
                int[] arr = rnd.ints(n, -1_000_000, 1_000_000).toArray();

                // MergeSort
                Metrics m = new Metrics();
                int[] copy = arr.clone();
                MergeSortInstrumented ms = new MergeSortInstrumented(m);
                long t1 = System.nanoTime();
                ms.sort(copy);
                long t2 = System.nanoTime();
                fw.write(String.format("mergesort,%d,%d,%d,%d,%d\n",
                        n, (t2 - t1), m.comparisons, m.allocations, m.maxDepth));
            }
        }
    }
}
