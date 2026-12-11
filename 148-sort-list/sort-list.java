/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // 1. Find the total length of the linked list
        int length = 0;
        ListNode node = head;
        while (node != null) {
            length++;
            node = node.next;
        }

        ListNode dummy = new ListNode(0, head);

        // 2. Iteratively split and merge sublists of size 1, 2, 4, 8, ...
        for (int step = 1; step < length; step <<= 1) {
            ListNode prev = dummy;
            ListNode curr = dummy.next;

            while (curr != null) {
                ListNode left = curr;
                ListNode right = split(left, step);
                curr = split(right, step);

                // Merge left and right, attaching the result to prev
                prev = merge(left, right, prev);
            }
        }

        return dummy.next;
    }

    // Cuts the list after 'step' nodes and returns the head of the remainder
    private ListNode split(ListNode head, int step) {
        if (head == null) return null;

        for (int i = 1; head.next != null && i < step; i++) {
            head = head.next;
        }

        ListNode nextHead = head.next;
        head.next = null; // Sever the sublist
        return nextHead;
    }

    // Merges two sorted lists, attaches to 'prev', and returns the new tail
    private ListNode merge(ListNode l1, ListNode l2, ListNode prev) {
        ListNode curr = prev;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }
            curr = curr.next;
        }

        curr.next = (l1 != null) ? l1 : l2;

        // Advance curr to the very end of the merged segment so it acts as 'prev' next iteration
        while (curr.next != null) {
            curr = curr.next;
        }

        return curr;
    }
}