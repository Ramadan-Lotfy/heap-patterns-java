package com.dsa.heaps;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Median of an Integer Stream
 *
 * Maintain the running median of a stream of integers.
 *
 * Strategy: two heaps kept balanced
 *   - leftHalf  (max-heap) → stores the smaller half
 *   - rightHalf (min-heap) → stores the larger half
 *
 * Invariant:
 *   leftHalf.size() == rightHalf.size()      → even total  → median = average of both tops
 *   leftHalf.size() == rightHalf.size() + 1  → odd total   → median = leftHalf.peek()
 *
 * Time : O(log n) per add, O(1) per getMedian
 * Space: O(n)
 */
public class MedianOfStream {

    private final PriorityQueue<Integer> leftHalf  = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> rightHalf = new PriorityQueue<>();

    public void add(int num) {
        if (leftHalf.isEmpty() || num <= leftHalf.peek()) {
            leftHalf.offer(num);
            if (leftHalf.size() > rightHalf.size() + 1)
                rightHalf.offer(leftHalf.poll());
        } else {
            rightHalf.offer(num);
            if (leftHalf.size() < rightHalf.size())
                leftHalf.offer(rightHalf.poll());
        }
    }

    public double getMedian() {
        if (leftHalf.size() == rightHalf.size())
            return (leftHalf.peek() + rightHalf.peek()) / 2.0;
        return leftHalf.peek();
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        MedianOfStream stream = new MedianOfStream();

        stream.add(1);  System.out.println(stream.getMedian()); // 1.0
        stream.add(2);  System.out.println(stream.getMedian()); // 1.5
        stream.add(3);  System.out.println(stream.getMedian()); // 2.0
        stream.add(4);  System.out.println(stream.getMedian()); // 2.5
        stream.add(5);  System.out.println(stream.getMedian()); // 3.0
    }
}