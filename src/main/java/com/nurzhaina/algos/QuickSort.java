package com.nurzhaina.algos;

import java.util.Random;

public class QuickSort {
    private final Random random = new Random();

    public void sort(int[] array) {
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] array, int low, int high) {
        while (low < high) {
            int pivotIndex = partition(array, low, high);

            // рекурсивно сортируем только меньшую часть
            if (pivotIndex - low < high - pivotIndex) {
                quickSort(array, low, pivotIndex - 1); // рекурсия в левую часть
                low = pivotIndex + 1; // итеративно двигаем вправо
            } else {
                quickSort(array, pivotIndex + 1, high); // рекурсия в правую часть
                high = pivotIndex - 1; // итеративно двигаем влево
            }
        }
    }

    private int partition(int[] array, int low, int high) {
        // выбираем случайный pivot и меняем с последним
        int pivotIndex = low + random.nextInt(high - low + 1);
        swap(array, pivotIndex, high);

        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                i++;
                swap(array, i, j);
            }
        }
        swap(array, i + 1, high);
        return i + 1;
    }

    private void swap(int[] array, int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
