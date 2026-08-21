package org.example;

import java.util.Map;

public class Main {
    public static void main(String[] args) {

        StringBuilder builder = new StringBuilder("a");

        Object[] array = new Object[]{ 1, 1, "a", 0.3, "a", 0.3, builder, null, null};

        Map<Object, Integer> frequencyMap = FrequencyAnalyzer.buildFrequencyMap(array);

        System.out.println(frequencyMap);

    }
}