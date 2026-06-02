package com.dsa.heaps;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Sliding Window Maximum  (LeetCode #239)
 *
 * Given an array and a window size k, return the maximum of each window
 * as it slides from left to right.
 *
 * Strategy: monotonic deque (decreasing order)
 *   - Each element stored as {value, index} pair
 *   - Remove from back  when back's value <= current (maintain decreasing order)
 *   - Remove from front when front's index is outside the window
 *   - Front is always the maximum of the current window
 *
 * Time : O(n) — each element added and removed at most once
 * Space: O(k) for the deque
 */
public class MaxSlidingWindow {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int[]         res   = new int[nums.length - k + 1];
        Deque<int[]>  dq    = new ArrayDeque<>(); // {value, index}
        int left  = 0;
        int right = 0;
        int ri    = 0;

        while (right < nums.length) {

            // Maintain monotonic decreasing order — remove smaller candidates
            while (!dq.isEmpty() && dq.peekLast()[0] <= nums[right])
                dq.pollLast();

            dq.addLast(new int[]{nums[right], right});

            if (right - left + 1 == k) {
                // Remove elements outside the window
                if (!dq.isEmpty() && dq.peekFirst()[1] < left)
                    dq.pollFirst();

                res[ri++] = dq.peekFirst()[0]; // front = window maximum
                left++;
            }

            right++;
        }

        return res;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        MaxSlidingWindow sol = new MaxSlidingWindow();

        System.out.println(Arrays.toString(
                sol.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3)));
        // [3, 3, 5, 5, 6, 7]

        System.out.println(Arrays.toString(
                sol.maxSlidingWindow(new int[]{1}, 1)));
        // [1]

        System.out.println(Arrays.toString(
                sol.maxSlidingWindow(new int[]{5,4,3,2,1}, 3)));
        // [5, 4, 3]

        System.out.println(Arrays.toString(
                sol.maxSlidingWindow(new int[]{1,2,3,4,5}, 3)));
        // [3, 4, 5]
    }
}