package com.practise;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SubarrayProductLessThanKTest {

    @Test
    void givenExample() {
        assertEquals(8, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{10, 5, 2, 6}, 100));
    }

    @Test
    void productEqualToKIsNotCounted() {
        // [2, 5] = 10 is not strictly less than 10 → only [2] and [5]
        assertEquals(2, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{2, 5}, 10));
    }

    @Test
    void allSubarraysValid() {
        // [1], [1], [1], [1,1], [1,1], [1,1,1] → 6
        assertEquals(6, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{1, 1, 1}, 2));
    }

    @Test
    void singleElementTooBig() {
        assertEquals(0, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{5}, 5));
    }

    @Test
    void kIsZero() {
        // every product is at least 1, so nothing is less than 0
        assertEquals(0, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{1, 2, 3}, 0));
    }

    @Test
    void kIsOne() {
        // every product is at least 1, so nothing is strictly less than 1
        assertEquals(0, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{1, 2, 3}, 1));
    }

    @Test
    void middleElementBreaksWindow() {
        // 100 alone is too big; valid: [1], [2], [3], [2,3] → 4
        assertEquals(4, SubarrayProductLessThanK.numSubarrayProductLessThanK(
                new int[]{1, 100, 2, 3}, 10));
    }
}