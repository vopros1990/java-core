package org.example;

public record Task(String payload) {

    public static Task withId(int id) {

        return new Task("Task #" + id);

    }

    @Override
    public String toString() {

        return this.payload();

    }

}
