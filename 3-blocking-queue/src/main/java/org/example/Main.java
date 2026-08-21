package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    public static void main(String[] args) {

        int availableProcessors = Runtime.getRuntime().availableProcessors();

        BlockingQueue<Task> taskBlockingQueue = new BlockingQueue<>();

        try (
                ExecutorService producersExecutor = Executors.newFixedThreadPool(availableProcessors);
                ExecutorService consumersExecutor = Executors.newFixedThreadPool(availableProcessors)
        ) {

            System.out.println("---- Start producing tasks ----");

            Future<?> producersFuture = producersExecutor.submit(
                    produceTasks(taskBlockingQueue, producersExecutor)
            );

            System.out.println("---- Start consuming tasks ----");

            Future<?> consumersFuture = consumersExecutor.submit(
                    consumeTasks(taskBlockingQueue, consumersExecutor)
            );

            blockUntilDone(producersFuture);

            System.out.println("---- Ended producing tasks ----");

            blockUntilDone(consumersFuture);

            System.out.println("---- Ended consuming tasks ----");

        }

    }

    private static Runnable produceTasks(
            BlockingQueue<Task> taskBlockingQueue,
            ExecutorService executor
    ) {

        return () -> {

            List<Future<?>> futures = new ArrayList<>(10_000);

            for (int i = 0; i < 10_000; i++) {

                int taskId = i;

                futures.add(
                        executor.submit(
                                () -> {
                                    Task task = Task.withId(taskId);

                                    taskBlockingQueue.enqueue(task);

                                    System.out.println("Produced " + task);

                                }
                        )
                );

            }

            blockUntilDone(futures);

        };

    }

    private static Runnable consumeTasks(
            BlockingQueue<Task> taskBlockingQueue,
            ExecutorService executor
    ) {

        return () -> {

            List<Future<?>> futures = new ArrayList<>(10_000);

            for (int i = 0; i < 10_000; i++) {

                futures.add(
                        executor.submit(
                                () -> {

                                    Task task = taskBlockingQueue.dequeue();

                                    System.out.println("Consumed " + task);

                                }
                        )
                );

            }

            blockUntilDone(futures);

        };

    }

    private static void blockUntilDone(List<Future<?>> futures) {

        futures.forEach(Main::blockUntilDone);

    }

    private static void blockUntilDone(Future<?> future) {

        try {

            future.get();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        } catch (ExecutionException e) {

            throw new RuntimeException(e);

        }

    }

}