package com.practise;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CarFleetTest {

    @Test
    void givenExample() {
        assertEquals(3, CarFleet.carFleet(12,
                new int[]{10, 8, 0, 5, 3}, new int[]{2, 4, 1, 1, 3}));
    }

    @Test
    void fractionalTimesDoNotMerge() {
        // 1.5 h vs 1.8 h: the int version wrongly returned 1
        assertEquals(2, CarFleet.carFleet(10, new int[]{7, 1}, new int[]{2, 5}));
    }

    @Test
    void singleCar() {
        assertEquals(1, CarFleet.carFleet(10, new int[]{3}, new int[]{3}));
    }

    @Test
    void catchesUpExactlyAtTarget() {
        // both arrive at 2.0 h → one fleet
        assertEquals(1, CarFleet.carFleet(10, new int[]{8, 6}, new int[]{1, 2}));
    }

    @Test
    void allSeparateFleets() {
        // times 1, 2, 3 from front to back: nobody catches up
        assertEquals(3, CarFleet.carFleet(10, new int[]{9, 8, 7}, new int[]{1, 1, 1}));
    }

    @Test
    void allMergeIntoOne() {
        // front car is slowest (9 h); the others would be faster, so they all join it
        assertEquals(1, CarFleet.carFleet(10, new int[]{1, 0}, new int[]{1, 10}));
    }
}