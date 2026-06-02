package com.dsa.heaps;

import java.util.*;

/**
 * K Most Frequent Strings  (LeetCode #692)
 *
 * Given an array of strings and an integer k, return the k most frequent
 * strings. Ties are broken by lexicographical order (smaller wins).
 *
 * Strategy: min-heap of size k
 *   - Comparator evicts the LEAST desirable element when size > k
 *   - On equal frequency → evict lexicographically LARGER string
 *   - On different frequency → evict LOWER frequency string
 *
 * Time : O(n log k)
 * Space: O(n) for frequency map + O(k) for heap
 */
public class KMostFrequentStrings {

    public List<String> topKFrequent(String[] words, int k) {
        // Count frequencies
        Map<String, Integer> freqs = new HashMap<>();
        for (String w : words)
            freqs.put(w, freqs.getOrDefault(w, 0) + 1);

        // Min-heap: least desirable element at top (gets evicted)
        PriorityQueue<String> minHeap = new PriorityQueue<>((a, b) -> {
            if (freqs.get(a).equals(freqs.get(b)))
                return b.compareTo(a);        // evict lex-larger
            return freqs.get(a) - freqs.get(b); // evict lower freq
        });

        for (String word : freqs.keySet()) {
            minHeap.offer(word);
            if (minHeap.size() > k)
                minHeap.poll();
        }

        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty())
            result.add(minHeap.poll());

        Collections.reverse(result);
        return result;
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        KMostFrequentStrings sol = new KMostFrequentStrings();

        System.out.println(sol.topKFrequent(
                new String[]{"i","love","leetcode","i","love","coding"}, 2));
        // [i, love]

        System.out.println(sol.topKFrequent(
                new String[]{"the","day","is","sunny","the","the","the","sunny","is","is"}, 4));
        // [the, is, sunny, day]

        System.out.println(sol.topKFrequent(new String[]{"c","b","a"}, 3));
        // [a, b, c]
    }
}