package com.nurzhaina.algos;

import com.nurzhaina.algos.util.Metrics;

public class MergeSortInstrumented {
    private final Metrics metrics;
    private static final int CUTOFF = 16;

    public MergeSortInstrumented(Metrics metrics) {
        this.metrics = metrics;
    }

    public void sort(int[] a) {
        int[] aux = new int[a.length];
        metrics.alloc(); // один буфер
        sort(a, aux, 0, a.length - 1);
    }

    private void sort(int[] a, int[] aux, int lo, int hi) {
        metrics.enter();
        if (hi - lo <= CUTOFF) {
            insertionSort(a, lo, hi);
            metrics.exit();
            return;
        }

        int mid = (lo + hi) >>> 1;
        sort(a, aux, lo, mid);
        sort(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
        metrics.exit();
    }

    private void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        System.arraycopy(a, lo, aux, lo, hi - lo + 1);

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) a[k] = aux[j++];
            else if (j > hi) a[k] = aux[i++];
            else {
                metrics.compare();
                if (aux[j] < aux[i]) a[k] = aux[j++];
                else a[k] = aux[i++];
            }
        }
    }

    private void insertionSort(int[] a, int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                metrics.compare();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else break;
            }
            a[j + 1] = key;
        }
    }
}
