package com.yuvaraj.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: https://leetcode.com/problems/valid-parentheses/
 * Pattern: Stack
 * Intuition: Like a pile of plates — every opener goes on top, and every closer must match the
 * plate on top; the last bracket opened is the first one that must be closed.
 * Time: O(n)   Space: O(n)
 */
public final class ValidParentheses {

    private ValidParentheses() {
    }

    /**
     * Returns whether every bracket in {@code s} is closed by the same type, in the correct order.
     *
     * @param s a string made of the characters {@code ()[]{}}
     * @return {@code true} if the brackets are balanced and correctly nested
     * @throws NullPointerException if {@code s} is null
     */
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if(stack.isEmpty()){
                    return false;
                }
                switch(c){
                    case ')':
                        if(stack.pop() != '(') return false;
                        break;
                    case '}':
                        if(stack.pop() != '{') return false;
                        break;
                    case ']':
                        if(stack.pop() != '[') return false;
                        break;
                }
            }
        }

        return stack.isEmpty();
    }
}
