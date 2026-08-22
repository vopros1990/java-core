package org.example;

import java.util.Random;

public class ProductService {

    private final Random random = new Random();

    public double fetchPrice(String productName) {

        throwRandom();

        sleepRandom();

        return randomDouble(0.0, 1000.0);

    }

    public String fetchDescription(String productName) {

        throwRandom();

        sleepRandom();

        return "Описание товара <" + productName + ">";

    }

    public double fetchRating(String productName) {

        throwRandom();

        sleepRandom();

        return randomDouble(0.0, 5.0);

    }

    private double randomDouble(double origin, double bound) {

        return Math.round(
                random.nextDouble(origin, bound) * 10.0
        ) / 10.0;

    }

    private void throwRandom() {

        int value = random.nextInt(0, 100);

        if (value > 80)
            throw new RuntimeException("Random Exception throw");

    }

    private void sleepRandom() {

        try {

            Thread.sleep(random.nextLong(1000, 3000));

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(e);

        }

    }

}
