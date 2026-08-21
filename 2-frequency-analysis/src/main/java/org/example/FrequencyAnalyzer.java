package org.example;

import java.util.HashMap;
import java.util.Map;

public class FrequencyAnalyzer {

    public static <T> Map<T, Integer> buildFrequencyMap(T[] objects) {

        Map<T, Integer> result = new HashMap<>();

        for (T element : objects)

            result.merge(element, 1, Integer::sum);

        return result;

    }

}
