package com.dsa.heaps;

import java.util.Random;

/**
 * Weighted Random Selection  (LeetCode #528)
 *
 * Given an array of weights, pick a random index where the probability
 * of picking index i is proportional to weights[i].
 *
 * Strategy: prefix sums + binary search (lower bound)
 *   1. Build prefix sums → each index owns a segment [prev, curr] on a number line
 *   2. Generate a random integer in [1, total]
 *   3. Binary search for the first prefix >= rand → that index is selected
 *
 * Time : O(n) build, O(log n) per pick
 * Space: O(n) for prefix array
 */
public class WeightedRandomSelection {

    private final int[] prefix;
    private final int   total;
    private final Random random = new Random();

    public WeightedRandomSelection(int[] weights) {
        prefix = new int[weights.length];
        prefix[0] = weights[0];
        for (int i = 1; i < weights.length; i++)
            prefix[i] = prefix[i - 1] + weights[i];
        total = prefix[prefix.length - 1];
    }

    public int pickIndex() {
        int rand = random.nextInt(total) + 1; // [1, total]

        // Lower bound binary search — first prefix >= rand
        int lo = 0, hi = prefix.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (prefix[mid] < rand) lo = mid + 1;
            else                    hi = mid;
        }
        return lo;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        int[] weights = {1, 3, 2, 4}; // total=10
        // expected probabilities: 10%, 30%, 20%, 40%
        WeightedRandomSelection wrs = new WeightedRandomSelection(weights);

        int[] counts = new int[weights.length];
        int   trials = 100_000;
        for (int i = 0; i < trials; i++)
            counts[wrs.pickIndex()]++;

        System.out.println("After " + trials + " picks:");
        for (int i = 0; i < weights.length; i++)
            System.out.printf("  index %d: %.1f%% (expected %.0f%%)%n",
                    i, counts[i] * 100.0 / trials,
                    weights[i] * 100.0 / 10);
    }
}