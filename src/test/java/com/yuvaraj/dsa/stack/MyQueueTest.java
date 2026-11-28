package com.yuvaraj.dsa.stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class MyQueueTest {

    @Test
    void followsLeetCodeExample() {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.peek());
        assertEquals(1, queue.pop());
        assertFalse(queue.empty());
    }

    @Test
    void popReturnsValuesInFirstInFirstOutOrder() {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        queue.push(3);
        assertEquals(1, queue.pop());
        assertEquals(2, queue.pop());
        assertEquals(3, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    void keepsOrderWhenPushesAndPopsInterleave() {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        assertEquals(1, queue.pop());
        queue.push(3);
        queue.push(4);
        assertEquals(2, queue.pop());
        assertEquals(3, queue.pop());
        queue.push(5);
        assertEquals(4, queue.pop());
        assertEquals(5, queue.pop());
    }

    @Test
    void peekDoesNotRemove() {
        MyQueue queue = new MyQueue();
        queue.push(7);
        queue.push(8);
        assertEquals(7, queue.peek());
        assertEquals(7, queue.peek());
        assertEquals(7, queue.pop());
        assertEquals(8, queue.peek());
    }

    @Test
    void notEmptyWhileItemsWaitOnlyInInbox() {
        MyQueue queue = new MyQueue();
        queue.push(1);
        assertFalse(queue.empty());
    }

    @Test
    void notEmptyWhileItemsWaitOnlyInOutbox() {
        MyQueue queue = new MyQueue();
        queue.push(1);
        queue.push(2);
        queue.pop();
        assertFalse(queue.empty());
    }

    @Test
    void handlesDuplicatesAndNegatives() {
        MyQueue queue = new MyQueue();
        queue.push(-1);
        queue.push(-1);
        queue.push(0);
        assertEquals(-1, queue.pop());
        assertEquals(-1, queue.pop());
        assertEquals(0, queue.pop());
    }

    @Test
    void handlesSingleElement() {
        MyQueue queue = new MyQueue();
        queue.push(42);
        assertEquals(42, queue.peek());
        assertEquals(42, queue.pop());
        assertTrue(queue.empty());
    }

    @Test
    void isEmptyWhenNew() {
        assertTrue(new MyQueue().empty());
    }

    @Test
    void throwsOnEmptyQueue() {
        assertThrows(NoSuchElementException.class, () -> new MyQueue().pop());
        assertThrows(NoSuchElementException.class, () -> new MyQueue().peek());
    }
}
