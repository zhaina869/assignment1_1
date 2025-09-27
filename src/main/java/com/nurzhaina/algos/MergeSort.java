package com.nurzhaina.algos;

public class MergeSort {
    private static final int CUTOFF = 16; // порог для insertion sort

    public void sort(int[] array) {
        int[] aux = new int[array.length]; // один общий буфер
        sort(array, aux, 0, array.length - 1);
    }

    private void sort(int[] array, int[] aux, int left, int right) {
        if (right - left <= CUTOFF) {
            insertionSort(array, left, right);
            return;
        }

        int mid = (left + right) / 2;
        sort(array, aux, left, mid);
        sort(array, aux, mid + 1, right);

        // если уже отсортировано — копировать не надо
        if (array[mid] <= array[mid + 1]) {
            return;
        }

        merge(array, aux, left, mid, right);
    }

    private void merge(int[] array, int[] aux, int left, int mid, int right) {
        // скопировать в буфер
        System.arraycopy(array, left, aux, left, right - left + 1);

        int i = left, j = mid + 1;
        for (int k = left; k <= right; k++) {
            if (i > mid) array[k] = aux[j++];
            else if (j > right) array[k] = aux[i++];
            else if (aux[j] < aux[i]) array[k] = aux[j++];
            else array[k] = aux[i++];
        }
    }

    private void insertionSort(int[] array, int left, int right) {
        for (int i = left + 1; i <= right; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= left && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }
}

