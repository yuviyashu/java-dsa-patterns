package com.yuvaraj.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class MinStackTest {

    @Test
    void followsLeetCodeExample() {
        MinStack stack = new MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        assertEquals(-3, stack.getMin());
        stack.pop();
        assertEquals(0, stack.top());
        assertEquals(-2, stack.getMin());
    }

    @Test
    void popReturnsValuesInLastInFirstOutOrder() {
        MinStack stack = new MinStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(3, stack.pop());
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
    }

    @Test
    void minRestoresAfterPoppingTheMinimum() {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(1);
        assertEquals(1, stack.getMin());
        stack.pop();
        assertEquals(3, stack.getMin());
        stack.pop();
        assertEquals(3, stack.getMin());
        stack.pop();
        assertEquals(5, stack.getMin());
    }

    @Test
    void tracksMinWhenPushedInAscendingOrder() {
        MinStack stack = new MinStack();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertEquals(1, stack.getMin());
        assertEquals(3, stack.top());
    }

    @Test
    void tracksMinWhenPushedInDescendingOrder() {
        MinStack stack = new MinStack();
        stack.push(3);
        assertEquals(3, stack.getMin());
        stack.push(2);
        assertEquals(2, stack.getMin());
        stack.push(1);
        assertEquals(1, stack.getMin());
    }

    @Test
    void keepsMinWhenDuplicateMinimumIsPopped() {
        MinStack stack = new MinStack();
        stack.push(2);
        stack.push(1);
        stack.push(1);
        stack.pop();
        assertEquals(1, stack.getMin());
        stack.pop();
        assertEquals(2, stack.getMin());
    }

    @Test
    void handlesNegativesAndIntegerExtremes() {
        MinStack stack = new MinStack();
        stack.push(Integer.MAX_VALUE);
        stack.push(-10);
        stack.push(Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, stack.getMin());
        stack.pop();
        assertEquals(-10, stack.getMin());
        stack.pop();
        assertEquals(Integer.MAX_VALUE, stack.getMin());
    }

    @Test
    void handlesSingleElement() {
        MinStack stack = new MinStack();
        stack.push(42);
        assertEquals(42, stack.top());
        assertEquals(42, stack.getMin());
        assertEquals(42, stack.pop());
    }

    @Test
    void canBeReusedAfterBecomingEmpty() {
        MinStack stack = new MinStack();
        stack.push(1);
        stack.pop();
        stack.push(9);
        assertEquals(9, stack.getMin());
        assertEquals(9, stack.top());
    }

    @Test
    void throwsWhenPoppingEmptyStack() {
        assertThrows(NoSuchElementException.class, () -> new MinStack().pop());
    }
}
