package com.yuvaraj.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: https://leetcode.com/problems/min-stack/
 * Pattern: Stack
 * Intuition: Like a pile of plates where each plate carries a sticky note saying "smallest plate
 * at or below me" — the top note is always the current minimum, even after plates are removed.
 * Time: O(1) per operation   Space: O(n)
 */
public class MinStack {
    private Deque<Integer> stack    = new ArrayDeque<>();
    private Deque<Integer> minStack = new ArrayDeque<>();

    public void push(int x) {
        stack.push(x);

        if(minStack.isEmpty()){
            minStack.push(x);
        }else {
            minStack.push(Math.min(x, getMin()));
        }
    }

    public int pop() {
        minStack.pop();
        return stack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
