package com.nurzhaina.algos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DeterministicSelectTest {

    @Test
    void testSelectMedian() {
        DeterministicSelect ds = new DeterministicSelect();
        int[] arr = {12, 3, 5, 7, 4, 19, 26};
        int median = ds.select(arr.clone(), arr.length / 2);
        assertEquals(7, median); // медиана = 7
    }

    @Test
    void testSelectSmallest() {
        DeterministicSelect ds = new DeterministicSelect();
        int[] arr = {7, 10, 4, 3, 20, 15};
        int smallest = ds.select(arr.clone(), 0);
        assertEquals(3, smallest);
    }

    @Test
    void testSelectLargest() {
        DeterministicSelect ds = new DeterministicSelect();
        int[] arr = {7, 10, 4, 3, 20, 15};
        int largest = ds.select(arr.clone(), arr.length - 1);
        assertEquals(20, largest);
    }
}
