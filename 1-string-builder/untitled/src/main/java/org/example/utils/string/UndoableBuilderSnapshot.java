package org.example.utils.string;

public record UndoableBuilderSnapshot(

        char[] buffer,
        int count

) { }
