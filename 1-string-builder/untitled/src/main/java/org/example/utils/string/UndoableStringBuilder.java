package org.example.utils.string;

public interface UndoableStringBuilder {

    UndoableStringBuilder append(String str);

    UndoableStringBuilder insert(String str, int index);

    UndoableStringBuilder undo();

    int length();

    String build();

    static UndoableStringBuilder of() {

        return new UndoableStringBuilderImpl();

    }

    static UndoableStringBuilder of(String str) {

        return new UndoableStringBuilderImpl(str);

    }

}
