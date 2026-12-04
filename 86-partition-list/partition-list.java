class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode beforeHead = new ListNode(0);
        ListNode afterHead = new ListNode(0);
        ListNode before = beforeHead;
        ListNode after = afterHead;

        while (head != null) {
            if (head.val < x) {
                before.next = head;
                before = head;
            } else {
                after.next = head;
                after = head;
            }
            head = head.next;
        }

        // Prevent cycles by terminating the "greater than or equal to x" list
        after.next = null;
        // Connect the two partitions
        before.next = afterHead.next;

        return beforeHead.next;
    }
}