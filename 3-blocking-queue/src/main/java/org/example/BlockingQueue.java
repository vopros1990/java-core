package org.example;

import java.util.ArrayDeque;
import java.util.Queue;

public class BlockingQueue<T> {

    private final static int QUEUE_SIZE = 10;

    private final Queue<T> queue = new ArrayDeque<>(20);

    public synchronized void enqueue(T task) {

        try {

            while (queue.size() == QUEUE_SIZE)

                this.wait();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        queue.add(task);

        this.notifyAll();

    }

    public synchronized T dequeue() {

        try {

            while (queue.isEmpty())

                this.wait();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

        T task = queue.poll();

        this.notifyAll();

        return task;

    }

    public synchronized int size() {

        return queue.size();

    }

}
