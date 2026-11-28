# Java DSA Patterns

[![CI](https://github.com/yuviyashu/java-dsa-patterns/actions/workflows/ci.yml/badge.svg)](https://github.com/yuviyashu/java-dsa-patterns/actions/workflows/ci.yml)

Data Structures & Algorithms problems solved in **Java**, organized by **pattern**,
with unit tests and complexity analysis for every solution.

Each solution includes:
- 🔗 Link to the original problem
- 💡 Intuition — a real-world analogy behind the approach
- ⏱️ Time and space complexity
- ✅ JUnit 6 tests

## Roadmap

```mermaid
flowchart TB
    subgraph row1 [" "]
        direction LR
        A[Hashing] --> B[Two Pointers] --> C[Sliding Window] --> H[Binary Search] --> I[Linked List]
    end
    subgraph row2 [" "]
        direction LR
        J[Stack] --> D[Graphs] --> E[Backtracking] --> F[Heap / Priority Queue] --> G[Dynamic Programming]
    end
    row1 --> row2
    style row1 fill:none,stroke:none
    style row2 fill:none,stroke:none
    classDef done fill:#2da44e,color:#fff,stroke:#2da44e
    classDef inprogress fill:#bf8700,color:#fff,stroke:#bf8700
    classDef next fill:#f6f8fa,color:#24292f,stroke:#8c959f
    class A,B,C,H,I done
    class J inprogress
    class D,E,F,G next
```

🟩 Done · 🟨 In progress · ⬜ Next

## Progress

| # | Problem | Pattern | Time | Space | Solution |
|---|---------|---------|------|-------|----------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Hashing | O(n) | O(n) | [Java](src/main/java/com/yuvaraj/dsa/hashing/TwoSum.java) |
| 2 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Hashing | O(n) | O(n) | [Java](src/main/java/com/yuvaraj/dsa/hashing/ContainsDuplicate.java) |
| 3 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Hashing | O(n·k log k) | O(n·k) | [Java](src/main/java/com/yuvaraj/dsa/hashing/GroupAnagrams.java) |
| 4 | Max Sum Subarray of Size K | Sliding Window | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/slidingwindow/MaxSumSubarray.java) |
| 5 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Two Pointers | O(n) | O(n) | [Java](src/main/java/com/yuvaraj/dsa/twopointers/IsPalindrome.java) |
| 6 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Two Pointers | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/twopointers/MaxArea.java) |
| 7 | [3Sum](https://leetcode.com/problems/3sum/) | Two Pointers | O(n²) | O(1)* | [Java](src/main/java/com/yuvaraj/dsa/twopointers/ThreeSum.java) |
| 8 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Sliding Window | O(n) | O(min(n, charset)) | [Java](src/main/java/com/yuvaraj/dsa/slidingwindow/LongestSubstring.java) |
| 9 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Sliding Window | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/slidingwindow/MaxProfit.java) |
| 10 | [Binary Search](https://leetcode.com/problems/binary-search/) | Binary Search | O(n log n)† | O(1) | [Java](src/main/java/com/yuvaraj/dsa/binarysearch/BinarySearch.java) |
| 11 | [Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Binary Search | O(log n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/binarysearch/SearchRange.java) |
| 12 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Binary Search | O(log n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/binarysearch/SearchInRotatedArray.java) |
| 13 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Linked List | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/linkedlist/LinkedList.java) |
| 14 | [Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Linked List | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/linkedlist/LinkedList.java) |
| 15 | [Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | Linked List | O(n) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/linkedlist/LinkedList.java) |
| 16 | [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Linked List | O(n + m) | O(1) | [Java](src/main/java/com/yuvaraj/dsa/linkedlist/LinkedList.java) |
| 17 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Stack | O(n) | O(n) | [Java](src/main/java/com/yuvaraj/dsa/stack/ValidParentheses.java) |
| 18 | [Min Stack](https://leetcode.com/problems/min-stack/) | Stack | O(1)‡ | O(n) | [Java](src/main/java/com/yuvaraj/dsa/stack/MinStack.java) |
| 19 | [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/) | Stack | O(1)§ | O(n) | [Java](src/main/java/com/yuvaraj/dsa/stack/MyQueue.java) |

<sub>Group Anagrams: n = number of strings, k = length of the longest string ·
\* excluding output and sort space ·
† includes sorting the input; the search itself is O(log n) ·
‡ per operation (push, pop, top, getMin) ·
§ amortized per operation; a single pop/peek can be O(n) when the outbox is refilled</sub>

## Pattern Notes

**Hashing**: Like a hotel reception register. Instead of knocking on every door
to find a guest, you look up the register and get the room number instantly.
Use it when you need O(1) "have I seen this before?" lookups.

**Two Pointers**: Like two people searching a sorted bookshelf from opposite ends
and walking toward each other. Each step safely eliminates options, turning
O(n²) brute force into O(n).

**Sliding Window**: Like a row of chairs with a fixed or flexible frame over it.
Instead of recounting every chair each time, add the one entering the frame and
drop the one leaving. Use it for contiguous subarray/substring problems.

**Binary Search**: Like finding a word in a dictionary. Open it in the middle,
see whether your word comes before or after that page, and throw away the half
it can't be in. Use it on sorted (or partly sorted) data to go from O(n) to O(log n).

**Linked List**: Like a conga line where each person only holds the shoulder of
the one in front. There's no jumping to the 5th person; you walk from the leader.
Most problems come down to carefully re-pointing who holds whom, often with
`prev` / `curr` / `next` pointers.

**Stack**: Like a pile of plates in a canteen. You can only add to the top or take
from the top, so the last plate in is the first one out (LIFO). Use it when the most
recent thing you saw is the next thing you need to resolve, such as matching brackets.

## Run the Tests

Uses the bundled Maven Wrapper, so no Maven install is needed:

```bash
./mvnw test
```

## Tech

Java 21 · JUnit 6 · Maven

---
Built by [Yuvaraj](https://www.linkedin.com/in/yuvaraj-k-77207a96) · Senior Java Tech Lead
