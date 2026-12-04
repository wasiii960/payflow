package com.practise;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RandomizedSetTest {

    // Calls getRandom many times and collects every value it returns
    private <K> Set<K> sample(RandomizedSet<K> set, int times) {
        Set<K> seen = new HashSet<>();
        for (int i = 0; i < times; i++) {
            seen.add(set.getRandom());
        }
        return seen;
    }

    @Test
    void leetCodeExample() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        assertTrue(set.insert(1));
        assertFalse(set.remove(2));
        assertTrue(set.insert(2));
        assertEquals(Set.of(1, 2), sample(set, 200));
        assertTrue(set.remove(1));
        assertFalse(set.insert(2));
        assertEquals(Integer.valueOf(2), set.getRandom());
    }

    @Test
    void insertDuplicateReturnsFalse() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        assertTrue(set.insert(5));
        assertFalse(set.insert(5));
        assertEquals(Set.of(5), sample(set, 50));
    }

    @Test
    void removeMissingReturnsFalse() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        set.insert(1);
        assertFalse(set.remove(99));
        assertEquals(Set.of(1), sample(set, 50));
    }

    @Test
    void removeMiddleElementKeepsOthers() {
        // fails if the moved last element's index is not updated in the map
        RandomizedSet<Integer> set = new RandomizedSet<>();
        set.insert(10);
        set.insert(20);
        set.insert(30);
        assertTrue(set.remove(10));                  // 30 moves into index 0
        assertEquals(Set.of(20, 30), sample(set, 300));
        assertTrue(set.remove(30));                  // must find 30 at its NEW index
        assertEquals(Set.of(20), sample(set, 50));
    }

    @Test
    void removeLastElement() {
        // fails if map.remove(val) runs before map.put(last, index)
        RandomizedSet<Integer> set = new RandomizedSet<>();
        set.insert(1);
        set.insert(2);
        assertTrue(set.remove(2));                   // val IS the last element
        assertFalse(set.remove(2));                  // must really be gone
        assertTrue(set.insert(2));                   // and insertable again
        assertEquals(Set.of(1, 2), sample(set, 200));
    }

    @Test
    void removeOnlyElementThenReinsert() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        set.insert(7);
        assertTrue(set.remove(7));
        assertTrue(set.insert(7));
        assertEquals(Integer.valueOf(7), set.getRandom());
    }

    @Test
    void manyInsertsAndRemoves() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        for (int i = 0; i < 100; i++) assertTrue(set.insert(i));
        for (int i = 0; i < 100; i += 2) assertTrue(set.remove(i));   // remove the evens
        Set<Integer> expected = new HashSet<>();
        for (int i = 1; i < 100; i += 2) expected.add(i);
        assertEquals(expected, sample(set, 5000));
        for (int i = 0; i < 100; i += 2) assertFalse(set.remove(i));  // evens are gone
    }

    @Test
    void largeValuesWork() {
        // values outside the Integer cache (-128..127)
        RandomizedSet<Integer> set = new RandomizedSet<>();
        assertTrue(set.insert(1000));
        assertTrue(set.insert(2000));
        assertTrue(set.remove(1000));
        assertEquals(Integer.valueOf(2000), set.getRandom());
    }

    @Test
    void worksWithStrings() {
        // the generic version should work for any type, not just Integer
        RandomizedSet<String> set = new RandomizedSet<>();
        assertTrue(set.insert("ali"));
        assertTrue(set.insert("sara"));
        assertFalse(set.insert("ali"));
        assertTrue(set.remove("ali"));
        assertEquals("sara", set.getRandom());
    }

    @Test
    void getRandomIsRoughlyUniform() {
        RandomizedSet<Integer> set = new RandomizedSet<>();
        set.insert(1);
        set.insert(2);
        set.insert(3);
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < 30_000; i++) {
            counts.merge(set.getRandom(), 1, Integer::sum);
        }
        // each should be about 10,000; the bounds are wide so this test isn't flaky
        for (int v : new int[]{1, 2, 3}) {
            int c = counts.getOrDefault(v, 0);
            assertTrue(c > 8_500 && c < 11_500, "value " + v + " returned " + c + " times");
        }
    }
}