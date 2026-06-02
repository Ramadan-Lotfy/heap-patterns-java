package com.dsa.heaps;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * Merge K Sorted Linked Lists  (LeetCode #23)
 *
 * Given an array of k sorted linked lists, merge them into one sorted list.
 *
 * Strategy: min-heap of size k
 *   - Push the head of each list into the heap
 *   - Pop the smallest node → add to output → push its next node
 *   - Repeat until heap is empty
 *
 * Time : O(n log k) where n = total nodes, k = number of lists
 * Space: O(k) for the heap
 */
public class MergeKSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<ListNode>(
                Comparator.comparingInt(node -> node.val)
        );

        // Push head of each list
        for (ListNode head : lists)
            if (head != null)
                heap.offer(head);

        ListNode dummy = new ListNode(-1);
        ListNode curr  = dummy;

        while (!heap.isEmpty()) {
            ListNode smallest = heap.poll();
            curr.next = smallest;
            curr      = curr.next;

            if (smallest.next != null)
                heap.offer(smallest.next);
        }

        return dummy.next;
    }

    // ── Helpers ────────────────────────────────────────────────────
    static ListNode build(int[] arr) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (int v : arr) { cur.next = new ListNode(v); cur = cur.next; }
        return dummy.next;
    }

    static void print(ListNode head) {
        StringBuilder sb = new StringBuilder();
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(" -> ");
            head = head.next;
        }
        System.out.println(sb);
    }

    // ── Tests ──────────────────────────────────────────────────────
    public static void main(String[] args) {
        MergeKSortedLists sol = new MergeKSortedLists();

        // [1->4->5], [1->3->4], [2->6]
        ListNode[] lists = {
                build(new int[]{1, 4, 5}),
                build(new int[]{1, 3, 4}),
                build(new int[]{2, 6})
        };
        print(sol.mergeKLists(lists)); // 1 -> 1 -> 2 -> 3 -> 4 -> 4 -> 5 -> 6

        // Single list
        ListNode[] single = { build(new int[]{1, 2, 3}) };
        print(sol.mergeKLists(single)); // 1 -> 2 -> 3

        // Empty input
        System.out.println(sol.mergeKLists(new ListNode[]{})); // null
    }
}