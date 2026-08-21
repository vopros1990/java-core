package org.example.utils.string;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class UndoableStringBuilderImpl implements UndoableStringBuilder {

    private final Deque<UndoableBuilderSnapshot> history = new ArrayDeque<>();

    private final static double EXPANSION_FACTOR = 0.25;

    private final static int INITIAL_CAPACITY = 16;

    private char[] buffer;

    private int count = 0;

    public UndoableStringBuilderImpl() {

        this.buffer = new char[INITIAL_CAPACITY];

    }

    public UndoableStringBuilderImpl(String str) {

        this.buffer = new char[ calculateCapacity(str.length()) ];

        writeCharsToBuffer(str);

        this.count = str.length();

    }

    @Override
    public UndoableStringBuilder append(String str) {

        backup();

        writeCharsToBuffer(str);

        return this;

    }

    @Override
    public UndoableStringBuilder insert(String str, int index) {

        requireCorrectIndex(index);

        backup();

        writeCharsToBuffer(str, index);

        return this;

    }

    @Override
    public UndoableStringBuilder undo() {

        restore();

        return this;

    }

    @Override
    public int length() {

        return count;

    }

    @Override
    public String build() {

        return this.toString();

    }

    @Override
    public String toString() {

        return new String(this.buffer, 0, this.count);

    }

    private void ensureEnoughBuffer(String str) {

        int newLength = this.count + str.length();

        if (this.buffer.length < newLength) {

            this.buffer = Arrays.copyOf(
                    this.buffer,
                    calculateCapacity(newLength)
            );

        }

    }

    private void writeCharsToBuffer(String str) {

        write(str, this.count);

        incrementCounter(str.length());

    }

    private void writeCharsToBuffer(String str, int index) {

        char[] tail = Arrays.copyOfRange(this.buffer, index, this.count);

        write(str, index);

        write(tail, index + str.length());

        incrementCounter(str.length());

    }

    private void write(char[] chars, int index) {

        for (int i = index, j = 0; i < chars.length + index && j < chars.length; i++, j++) {

            this.buffer[i] = chars[j];

        }

    }

    private void write(String str, int index) {

        ensureEnoughBuffer(str);

        str.getChars(
                0,
                str.length(),
                this.buffer,
                index
        );

    }

    private void incrementCounter(int amount) {

        this.count += amount;

    }

    private int calculateCapacity(int length) {

        return (int) (length / EXPANSION_FACTOR);

    }

    private void backup() {

        history.add(
                new UndoableBuilderSnapshot(
                        Arrays.copyOf(this.buffer, buffer.length),
                        this.count
                )
        );

    }

    private void restore() {

        UndoableBuilderSnapshot snapshot = history.pollLast();

        if (snapshot == null) return;

        this.buffer = snapshot.buffer();

        this.count = snapshot.count();

    }

    private void requireCorrectIndex(int index) {

        if (index < 0)
            throw new IllegalArgumentException("Индекс не может быть меньше нуля");

        if (index > this.count - 1)
            throw new IndexOutOfBoundsException("Индекс выходит за пределы доступного диапазона");

    }

}
