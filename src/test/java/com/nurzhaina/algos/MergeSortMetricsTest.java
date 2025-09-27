package com.nurzhaina.algos;

import com.nurzhaina.algos.util.Metrics;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.Random;

public class MergeSortMetricsTest {

    @Test
    void testSortCorrectnessAndMetrics() {
        int[] arr = new Random().ints(1000, -1000, 1000).toArray();
        int[] expected = arr.clone();
        Arrays.sort(expected);

        Metrics m = new Metrics();
        MergeSortInstrumented ms = new MergeSortInstrumented(m);
        ms.sort(arr);

        assertArrayEquals(expected, arr);
        assertTrue(m.comparisons > 0);
        assertTrue(m.maxDepth > 0);
    }
}
