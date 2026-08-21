package org.example.utils.string;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UndoableStringBuilderTest {

    @Test
    @DisplayName("Build correct string given to constructor")
    public void givenString_onConstruct_thenBuildString() {

        String testString = "Test string";

        UndoableStringBuilder builder = UndoableStringBuilder.of(testString);

        String actual = builder.build();

        String expected = "Test string";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Build empty string from empty builder")
    public void givenEmpty_onConstruct_thenBuildEmptyString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder.build();

        String expected = "";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Build empty string when append empty string")
    public void givenEmpty_onAppend_thenBuildEmptyString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder
                .append("")
                .build();

        String expected = "";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Build empty string when insert empty string")
    public void givenEmpty_onInsert_thenBuildEmptyString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder
                .insert("", 0)
                .build();

        String expected = "";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Build correct string when appending")
    public void givenStrings_onAppend_thenCorrectString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder
                .append("Test")
                .append(" ")
                .append("string")
                .build();

        String expected = "Test string";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Build correct string when inserting")
    public void givenString_onInsert_thenCorrectString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder
                .append("Test")
                .append("string")
                .insert(" ", 4)
                .build();

        String expected = "Test string";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Return empty string on empty builder when undo")
    public void givenEmptyBuilder_onUndo_thenEmptyString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder.build();

        String expected = "";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Return correct string when undo")
    public void givenInvocation_onUndo_thenCorrectString() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String actual = builder
                .append("Test")
                .append("string")
                .append("unwanted text")
                .undo()
                .build();

        String expected = "Test string";

        assertEquals(expected, actual);

    }

    @Test
    @DisplayName("Throw exception on negate index when insert")
    public void givenNegateIndex_onInsert_thenThrowException() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        assertThrows(IllegalArgumentException.class, () -> builder.insert("", -1));

    }

    @Test
    @DisplayName("Throw exception on out of bounds index when insert")
    public void givenOutOfBoundsIndex_onInsert_thenThrowException() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String testString = "Test string";

        builder.append(testString);

        assertThrows(IndexOutOfBoundsException.class, () -> builder.insert("test", testString.length()));

    }

    @Test
    @DisplayName("Return correct length when invoking length()")
    public void givenInvocation_onLength_thenReturnCorrect() {

        UndoableStringBuilder builder = UndoableStringBuilder.of();

        String testString = "Test string";

        int actual = builder
                .append(testString)
                .length();

        int expected = testString.length();

        assertEquals(expected, actual);

    }

}
