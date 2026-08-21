package org.example.utils.string;

import java.util.Arrays;

public class UndoableStringBuilderImpl implements UndoableStringBuilder {

    private char[] buffer;

    private int count = 0;

    private final static double EXPANSION_FACTOR = 0.5;

    private final static int INITIAL_CAPACITY = 16;

    public UndoableStringBuilderImpl() {

        this.buffer = new char[INITIAL_CAPACITY];

    }

    public UndoableStringBuilderImpl(String str) {

        this.buffer = new char[ calculateCapacity(str.length()) ];

        writeCharsToBuffer(str);

        this.count += str.length();

    }

    private void ensureEnoughBuffer(String str) {

        int newLength = this.buffer.length + str.length();

        if (this.buffer.length < newLength) {

            this.buffer = Arrays.copyOf(
                    this.buffer,
                    calculateCapacity(newLength)
            );

        }

    }

    private void writeCharsToBuffer(String str) {

        str.getChars(
                0,
                str.length() - 1,
                this.buffer,
                0
        );

    }

    private int calculateCapacity(int length) {

        return (int) (length * EXPANSION_FACTOR);

    }

    @Override
    public UndoableStringBuilder append(String str) {

        ensureEnoughBuffer(str);

        return null;

    }

    @Override
    public UndoableStringBuilder insert(String str, int index) {

        return null;

    }

    @Override
    public UndoableStringBuilder undo() {

        return null;

    }

    @Override
    public int length() {

        return count;

    }

}
