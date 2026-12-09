package com.practise;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubsetsTest {

    // turns the answer into a set of sorted subsets, so order doesn't matter
    private static Set<List<Integer>> normalize(List<List<Integer>> subsets) {
        Set<List<Integer>> set = new HashSet<>();
        for (List<Integer> s : subsets) {
            List<Integer> copy = new ArrayList<>(s);
            Collections.sort(copy);
            set.add(copy);
        }
        return set;
    }

    @Test
    void givenExample() {
        List<List<Integer>> result = Subsets.subsets(new int[]{1, 2, 3});
        Set<List<Integer>> expected = Set.of(
                List.of(), List.of(1), List.of(2), List.of(3),
                List.of(1, 2), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3));
        assertEquals(8, result.size());              // no duplicates, nothing missing
        assertEquals(expected, normalize(result));
    }

    @Test
    void singleElement() {
        List<List<Integer>> result = Subsets.subsets(new int[]{5});
        assertEquals(2, result.size());
        assertEquals(Set.of(List.of(), List.of(5)), normalize(result));
    }

    @Test
    void emptyArray() {
        // only the empty subset
        List<List<Integer>> result = Subsets.subsets(new int[]{});
        assertEquals(1, result.size());
        assertEquals(Set.of(List.of()), normalize(result));
    }

    @Test
    void countDoublesWithEachElement() {
        assertEquals(16, Subsets.subsets(new int[]{1, 2, 3, 4}).size());
        assertEquals(32, Subsets.subsets(new int[]{1, 2, 3, 4, 5}).size());
    }

    @Test
    void negativeNumbers() {
        List<List<Integer>> result = Subsets.subsets(new int[]{-1, 0});
        assertEquals(Set.of(List.of(), List.of(-1), List.of(0), List.of(-1, 0)),
                normalize(result));
    }

    @Test
    void originalSubsetsAreNotModified() {
        // catches adding into the old list instead of a copy
        List<List<Integer>> result = Subsets.subsets(new int[]{1, 2});
        assertEquals(Set.of(List.of(), List.of(1), List.of(2), List.of(1, 2)),
                normalize(result));
        assertEquals(4, result.size());
    }
}