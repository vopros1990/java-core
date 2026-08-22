package org.example;

public class Main {
    public static void main(String[] args) {

        DataAggregator dataAggregator = new DataAggregator(new ProductService());

        for (int i = 0; i < 10; i++) {

            ProductInfo laptop = dataAggregator.aggregateProductInfo("Ноутбук");

            System.out.println(laptop);

        }

    }
}