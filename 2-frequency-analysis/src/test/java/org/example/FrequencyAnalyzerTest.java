package org.example;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FrequencyAnalyzerTest {

    @Test
    public void givenArrayOfSameType_whenBuildFrequencyMap_thenReturnCorrectMap() {

        Integer[] array = new Integer[] { 1, 2, 2, 3, 3, 3 };

        Map<Integer, Integer> actual = FrequencyAnalyzer.buildFrequencyMap(array);

        Map<Integer, Integer> expected = new HashMap<>(3);

        expected.put(1, 1);
        expected.put(2, 2);
        expected.put(3, 3);

        assertEquals(expected, actual);

    }

    @Test
    public void givenArrayOfObjects_whenBuildFrequencyMap_thenReturnCorrectMap() {

        Object firstObject = new Object();

        Object secondObject = new Object();

        Object[] array = new Object[]{ 1, 1, "a", "a", 0.3, firstObject, firstObject, secondObject, null, null};

        Map<Object, Integer> actual = FrequencyAnalyzer.buildFrequencyMap(array);

        Map<Object, Integer> expected = new HashMap<>(3);

        expected.put(1, 2);
        expected.put("a", 2);
        expected.put(0.3, 1);
        expected.put(firstObject, 2);
        expected.put(secondObject, 1);
        expected.put(null, 2);

        assertEquals(expected, actual);

    }

}
