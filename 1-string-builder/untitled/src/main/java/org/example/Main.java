package org.example;

import org.example.utils.string.UndoableStringBuilder;

public class Main {

    public static void main(String[] args) {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        builder.append("Hello")
                .append("World")
                .insert(" ", 5)
                .append(" Unneeded text")
                .undo();

        System.out.println(builder.build());

    }

}