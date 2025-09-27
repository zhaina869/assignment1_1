package com.nurzhaina.algos;

import java.util.Arrays;

public class DeterministicSelect {

    public int select(int[] array, int k) {
        if (k < 0 || k >= array.length) {
            throw new IllegalArgumentException("k out of bounds");
        }
        return select(array, 0, array.length - 1, k);
    }

    private int select(int[] array, int left, int right, int k) {
        while (true) {
            if (left == right) {
                return array[left];
            }

            int pivotIndex = medianOfMedians(array, left, right);
            pivotIndex = partition(array, left, right, pivotIndex);

            if (k == pivotIndex) {
                return array[k];
            } else if (k < pivotIndex) {
                right = pivotIndex - 1; // идем влево
            } else {
                left = pivotIndex + 1; // идем вправо
            }
        }
    }

    private int partition(int[] array, int left, int right, int pivotIndex) {
        int pivotValue = array[pivotIndex];
        swap(array, pivotIndex, right);
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            if (array[i] < pivotValue) {
                swap(array, storeIndex, i);
                storeIndex++;
            }
        }
        swap(array, right, storeIndex);
        return storeIndex;
    }

    private int medianOfMedians(int[] array, int left, int right) {
        int n = right - left + 1;
        if (n < 5) {
            Arrays.sort(array, left, right + 1);
            return left + n / 2;
        }

        int numMedians = 0;
        for (int i = left; i <= right; i += 5) {
            int subRight = Math.min(i + 4, right);
            Arrays.sort(array, i, subRight + 1);
            int medianIndex = i + (subRight - i) / 2;
            swap(array, left + numMedians, medianIndex);
            numMedians++;
        }

        return medianOfMedians(array, left, left + numMedians - 1);
    }

    private void swap(int[] array, int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}

