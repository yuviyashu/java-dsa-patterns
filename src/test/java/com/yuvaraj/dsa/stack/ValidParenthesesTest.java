package com.yuvaraj.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidParenthesesTest {

    @Test
    void acceptsSinglePair() {
        assertTrue(ValidParentheses.isValid("()"));
    }

    @Test
    void acceptsSideBySidePairs() {
        assertTrue(ValidParentheses.isValid("()[]{}"));
    }

    @Test
    void acceptsNestedPairs() {
        assertTrue(ValidParentheses.isValid("{[()]}"));
    }

    @Test
    void acceptsRepeatedSameType() {
        assertTrue(ValidParentheses.isValid("(())(())"));
    }

    @Test
    void rejectsMismatchedType() {
        assertFalse(ValidParentheses.isValid("(]"));
    }

    @Test
    void rejectsInterleavedPairs() {
        assertFalse(ValidParentheses.isValid("([)]"));
    }

    @Test
    void rejectsUnclosedOpener() {
        assertFalse(ValidParentheses.isValid("(("));
        assertFalse(ValidParentheses.isValid("{[]"));
    }

    @Test
    void rejectsCloserWithNoOpener() {
        assertFalse(ValidParentheses.isValid("())"));
        assertFalse(ValidParentheses.isValid("]["));
    }

    @Test
    void rejectsSingleBracket() {
        assertFalse(ValidParentheses.isValid("("));
        assertFalse(ValidParentheses.isValid(")"));
    }

    @Test
    void acceptsEmptyString() {
        assertTrue(ValidParentheses.isValid(""));
    }

    @Test
    void throwsOnNullString() {
        assertThrows(NullPointerException.class, () -> ValidParentheses.isValid(null));
    }
}
