package com.yuvaraj.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: https://leetcode.com/problems/implement-queue-using-stacks/
 * Pattern: Stack
 * Intuition: Like an office with an inbox and an outbox tray — new letters land on the inbox, and
 * only when the outbox runs dry do you flip the whole inbox pile over into it, so the oldest
 * letter ends up on top.
 * Time: O(1) amortized per operation   Space: O(n)
 */
public class MyQueue {
    private final Deque<Integer> inbox  = new ArrayDeque<>();
    private final Deque<Integer> outbox = new ArrayDeque<>();

    public void push(int x) {
        inbox.push(x);
    }

    public int pop() {
        moveIfNeeded();
        return outbox.pop();
    }

    public int peek() {
        moveIfNeeded();
        return outbox.getFirst();
    }

    public boolean empty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    private void moveIfNeeded() {
        if(outbox.isEmpty()){
            while(!inbox.isEmpty()){
                outbox.push(inbox.pop());
            }
        }
    }
}