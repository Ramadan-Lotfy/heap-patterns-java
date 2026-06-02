package com.dsa.heaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Sort a K-Sorted Array
 *
 * Given an array where every element is at most k positions away from its
 * sorted position, sort the array efficiently.
 *
 * Strategy: sliding window min-heap of size k+1
 *   - The minimum of any k+1 consecutive elements is the globally next smallest
 *   - Pop the min → place it → push the next element → slide the window
 *
 * Time : O(n log k) vs O(n log n) for full sort
 * Space: O(k) for the heap
 */
public class SortKSortedArray {

    public ArrayList<Integer> sortKSortedArray(ArrayList<Integer> nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Populate heap with first k+1 elements
        for (int i = 0; i <= k && i < nums.size(); i++)
            minHeap.offer(nums.get(i));

        int insertIndex = 0;

        // Slide the window
        for (int i = k + 1; i < nums.size(); i++) {
            nums.set(insertIndex++, minHeap.poll());
            minHeap.offer(nums.get(i));
        }

        // Drain remaining elements
        while (!minHeap.isEmpty())
            nums.set(insertIndex++, minHeap.poll());

        return nums;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        SortKSortedArray sol = new SortKSortedArray();

        ArrayList<Integer> n1 = new ArrayList<>(Arrays.asList(3,2,1,5,4,7,6));
        System.out.println(sol.sortKSortedArray(n1, 2)); // [1,2,3,4,5,6,7]

        ArrayList<Integer> n2 = new ArrayList<>(Arrays.asList(6,5,3,2,8,10,9));
        System.out.println(sol.sortKSortedArray(n2, 3)); // [2,3,5,6,8,9,10]

        ArrayList<Integer> n3 = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        System.out.println(sol.sortKSortedArray(n3, 0)); // [1,2,3,4,5]
    }
}