package org.example;

import java.util.concurrent.*;

public class DataAggregator {

    private final ProductService service;

    public DataAggregator(ProductService service) {
        this.service = service;
    }

    public ProductInfo aggregateProductInfo(String productName) {

        try (ExecutorService executorService = Executors.newFixedThreadPool(4)) {

            CompletableFuture<Double> fetchPrice =
                    CompletableFuture
                            .supplyAsync(() -> service.fetchPrice(productName), executorService)
                            .exceptionally((ex) -> 0.0);

            CompletableFuture<String> fetchDescription =
                    CompletableFuture
                            .supplyAsync(() -> service.fetchDescription(productName), executorService)
                            .exceptionally((ex) -> "Нет данных");

            CompletableFuture<Double> fetchRating =
                    CompletableFuture
                            .supplyAsync(() -> service.fetchRating(productName), executorService)
                            .exceptionally((ex) -> 0.0);

            return CompletableFuture.allOf(fetchPrice, fetchDescription, fetchRating)
                    .thenApply(v -> new ProductInfo(
                            productName,
                            fetchPrice.join(),
                            fetchDescription.join(),
                            fetchRating.join()
                    )).get();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException("Thread was interrupted");

        } catch (ExecutionException e) {

            throw new RuntimeException("Execution exception occurred");

        }

    }

}
