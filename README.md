# Heap Patterns in Java

A clean, well-documented collection of the most important heap and priority queue patterns in Java — built while working through coding interview preparation.

Every file is self-contained, runnable, and includes inline explanations of the algorithm, complexity analysis, and test cases.

---

## Table of Contents

- [What is a Heap?](#what-is-a-heap)
- [Java Cheat Sheet](#java-cheat-sheet)
- [Patterns](#patterns)
    - [1. Median of a Stream](#1-median-of-a-stream)
    - [2. K Most Frequent Strings](#2-k-most-frequent-strings)
    - [3. Merge K Sorted Lists](#3-merge-k-sorted-lists)
    - [4. Sort a K-Sorted Array](#4-sort-a-k-sorted-array)
    - [5. Sliding Window Maximum](#5-sliding-window-maximum)
    - [6. Weighted Random Selection](#6-weighted-random-selection)
- [Complexity Summary](#complexity-summary)
- [Signal Phrases](#signal-phrases)
- [Running the Code](#running-the-code)

---

## What is a Heap?

A heap is a **complete binary tree** stored as an array, satisfying one rule:

- **Min-Heap** — every parent ≤ its children → top is always the minimum
- **Max-Heap** — every parent ≥ its children → top is always the maximum

```
Min-Heap:                    Stored as array:
       1                     [ 1, 3, 5, 7, 4, 8, 6 ]
     /   \                     0  1  2  3  4  5  6
    3     5
   / \   / \        parent(i)      = (i-1) / 2
  7   4 8   6       left child(i)  = 2i + 1
                    right child(i) = 2i + 2
```

No pointer chasing — the tree structure is implied by index math, making heaps cache-friendly and memory efficient.

---

## Java Cheat Sheet

```java
// Min-heap (default) — smallest element at top
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Max-heap — largest element at top
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

// Custom comparator — sort by a field
PriorityQueue<int[]> heap = new PriorityQueue<>(
    Comparator.comparingInt(a -> a[1])
);

// Custom lambda comparator
PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
    if (freqs.get(a).equals(freqs.get(b)))
        return b.compareTo(a);          // tie-break
    return freqs.get(a) - freqs.get(b); // by frequency
});

// Core operations
heap.offer(x);    // insert       O(log n)
heap.poll();      // remove top   O(log n)
heap.peek();      // view top     O(1)
heap.size();      // size         O(1)
heap.isEmpty();   // check empty  O(1)
```

---

## Patterns

### 1. Median of a Stream

**File:** [`src/heaps/MedianOfStream.java`](src/heaps/MedianOfStream.java)

Maintain the running median of a stream of integers using two heaps.

```
leftHalf  (max-heap) → smaller half → top = largest of smaller half
rightHalf (min-heap) → larger half  → top = smallest of larger half

Invariant: |leftHalf.size() - rightHalf.size()| <= 1

Even total → median = (leftHalf.peek() + rightHalf.peek()) / 2.0
Odd total  → median = leftHalf.peek()
```

```java
MedianOfStream stream = new MedianOfStream();
stream.add(1);  stream.getMedian(); // 1.0
stream.add(2);  stream.getMedian(); // 1.5
stream.add(3);  stream.getMedian(); // 2.0
```

| Operation | Time | Space |
|-----------|------|-------|
| `add(num)` | O(log n) | O(n) |
| `getMedian()` | O(1) | — |

---

### 2. K Most Frequent Strings

**File:** [`src/heaps/KMostFrequentStrings.java`](src/heaps/KMostFrequentStrings.java)  
**LeetCode:** [#692 Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/)

Find the K most frequent strings. Ties broken by lexicographical order (smaller wins).

```
Strategy: min-heap of size k
  Comparator evicts the LEAST desirable word when size > k:
  - Equal frequency   → evict lexicographically LARGER  (keep smaller)
  - Unequal frequency → evict LOWER frequency            (keep higher)
```

```java
topKFrequent(["i","love","leetcode","i","love","coding"], 2)
// → ["i", "love"]
```

| | Time | Space |
|--|------|-------|
| Build freq map | O(n) | O(n) |
| Heap operations | O(n log k) | O(k) |

---

### 3. Merge K Sorted Lists

**File:** [`src/heaps/MergeKSortedLists.java`](src/heaps/MergeKSortedLists.java)  
**LeetCode:** [#23 Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)

Merge k sorted linked lists into one sorted list.

```
Strategy: min-heap of size k
  1. Push head of each list into heap
  2. Pop smallest node → add to output
  3. Push popped node's next into heap
  4. Repeat until heap empty
```

```
Input:  [1->4->5], [1->3->4], [2->6]
Output: 1->1->2->3->4->4->5->6
```

| | Time | Space |
|--|------|-------|
| Overall | O(n log k) | O(k) |

where n = total nodes, k = number of lists.

---

### 4. Sort a K-Sorted Array

**File:** [`src/heaps/SortKSortedArray.java`](src/heaps/SortKSortedArray.java)

Sort an array where every element is at most k positions from its correct sorted position.

```
Strategy: sliding min-heap of size k+1
  The minimum of any k+1 consecutive elements is guaranteed
  to be the globally next smallest unseen element.

  Input:  [3, 2, 1, 5, 4, 7, 6]  k=2
  Output: [1, 2, 3, 4, 5, 6, 7]
```

| | Naive sort | K-sorted heap |
|--|-----------|---------------|
| Time | O(n log n) | **O(n log k)** |
| Space | O(1) | O(k) |

---

### 5. Sliding Window Maximum

**File:** [`src/heaps/MaxSlidingWindow.java`](src/heaps/MaxSlidingWindow.java)  
**LeetCode:** [#239 Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)

Return the maximum of each window of size k as it slides across the array.

```
Strategy: monotonic deque (decreasing)
  Each element stored as {value, index}

  Remove from BACK  → when back value  <= current (maintain decreasing order)
  Remove from FRONT → when front index is outside window
  FRONT             → always the current window maximum

  nums=[1,3,-1,-3,5,3,6,7], k=3
  →    [3, 3,  5, 5, 6, 7]
```

| | Naive | Monotonic deque |
|--|-------|-----------------|
| Time | O(n·k) | **O(n)** |
| Space | O(1) | O(k) |

---

### 6. Weighted Random Selection

**File:** [`src/heaps/WeightedRandomSelection.java`](src/heaps/WeightedRandomSelection.java)  
**LeetCode:** [#528 Random Pick with Weight](https://leetcode.com/problems/random-pick-with-weight/)

Pick a random index where the probability is proportional to its weight.

```
Strategy: prefix sums + lower bound binary search

  weights = [1, 3, 2, 4]   total = 10
  prefix  = [1, 4, 6, 10]

  rand in [1,10]:
    rand=1    → prefix[0]=1  >= 1 → index 0  (10% chance)
    rand=2..4 → prefix[1]=4  >= 2 → index 1  (30% chance)
    rand=5..6 → prefix[2]=6  >= 5 → index 2  (20% chance)
    rand=7..10→ prefix[3]=10 >= 7 → index 3  (40% chance)
```

| Operation | Time | Space |
|-----------|------|-------|
| Constructor | O(n) | O(n) |
| `pickIndex()` | O(log n) | O(1) |

---

## Complexity Summary

| Problem | Time | Space | Key Structure |
|---------|------|-------|---------------|
| Median of Stream | O(log n) per op | O(n) | 2 heaps |
| K Most Frequent | O(n log k) | O(n) | min-heap size k |
| Merge K Lists | O(n log k) | O(k) | min-heap size k |
| K-Sorted Array | O(n log k) | O(k) | min-heap size k+1 |
| Sliding Window Max | O(n) | O(k) | monotonic deque |
| Weighted Random | O(log n) pick | O(n) | prefix + binary search |

---

## Signal Phrases

When you see these phrases in a problem → reach for a heap:

```
"find the K largest / smallest"
"K most / least frequent"
"median of a stream"
"merge K sorted lists / arrays"
"top K anything"
"sliding window maximum / minimum"
"next task with highest priority"
```

---

## Running the Code

Each file has a `main` method with test cases. To run any file:

```bash
# Compile all
javac -d out src/com.dsa.heaps/*.java

# Run individual class
java -cp out heaps.MedianOfStream
java -cp out heaps.KMostFrequentStrings
java -cp out heaps.MergeKSortedLists
java -cp out heaps.SortKSortedArray
java -cp out heaps.MaxSlidingWindow
java -cp out heaps.WeightedRandomSelection
```

Or open the project in IntelliJ IDEA / VS Code and run each file directly.

---

## Related Patterns

- [Sliding Window](../sliding-window/) — `MaxSlidingWindow` bridges both patterns
- [Binary Search](../binary-search/) — `WeightedRandomSelection` uses lower bound search
- [Linked Lists](../linked-lists/) — `MergeKSortedLists` combines heaps with linked lists

---

*Built while working through coding interview patterns in Java. Problems sourced from LeetCode and coding interview preparation books.*