package com.practise;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class AsteroidCollisionTest {

    @Test
    void smallerLeftMoverExplodes() {
        assertArrayEquals(new int[]{5, 10},
                AsteroidCollision.asteroidCollision(new int[]{5, 10, -5}));
    }

    @Test
    void sameSizeBothExplode() {
        assertArrayEquals(new int[]{},
                AsteroidCollision.asteroidCollision(new int[]{8, -8}));
    }

    @Test
    void leftMoverDestroysOneThenExplodes() {
        // mock bug: returned [10, -5] because the "top bigger" case was missing
        assertArrayEquals(new int[]{10},
                AsteroidCollision.asteroidCollision(new int[]{10, 2, -5}));
    }

    @Test
    void movingApartNeverCollide() {
        assertArrayEquals(new int[]{-2, -1, 1, 2},
                AsteroidCollision.asteroidCollision(new int[]{-2, -1, 1, 2}));
    }

    @Test
    void bigLeftMoverDestroysEverything() {
        // your clarifying question from the mock
        assertArrayEquals(new int[]{-11},
                AsteroidCollision.asteroidCollision(new int[]{5, 10, -11}));
    }

    @Test
    void survivorJoinsEarlierLeftMover() {
        // after destroying 3, the top is -5 (same direction) → push -4
        assertArrayEquals(new int[]{-5, -4},
                AsteroidCollision.asteroidCollision(new int[]{-5, 3, -4}));
    }

    @Test
    void flagResetAfterMutualDestruction() {
        // mock bug: isAlive stayed false after 1 and -1 exploded, so -5 was lost
        assertArrayEquals(new int[]{-5},
                AsteroidCollision.asteroidCollision(new int[]{1, -1, 2, -5}));
    }

    @Test
    void laterAsteroidsStillPushedAfterCollision() {
        assertArrayEquals(new int[]{2, 3},
                AsteroidCollision.asteroidCollision(new int[]{1, -1, 2, 3}));
    }

    @Test
    void allMovingRight() {
        assertArrayEquals(new int[]{1, 2, 3},
                AsteroidCollision.asteroidCollision(new int[]{1, 2, 3}));
    }

    @Test
    void allMovingLeft() {
        assertArrayEquals(new int[]{-3, -2, -1},
                AsteroidCollision.asteroidCollision(new int[]{-3, -2, -1}));
    }

    @Test
    void equalCollisionInTheMiddle() {
        // -2 destroys 1, then meets 2: same size, both explode
        assertArrayEquals(new int[]{10},
                AsteroidCollision.asteroidCollision(new int[]{10, 2, 1, -2}));
    }

    @Test
    void emptyInput() {
        assertArrayEquals(new int[]{},
                AsteroidCollision.asteroidCollision(new int[]{}));
    }

    @Test
    void singleAsteroid() {
        assertArrayEquals(new int[]{-7},
                AsteroidCollision.asteroidCollision(new int[]{-7}));
    }
}