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
    //[0, n-1, 1, n-2, 2, n-3, ...]
    public void reorderList(ListNode head) {
        Deque<ListNode> stack = new ArrayDeque<>();
        ListNode curr = head;
        int len = 0;

        while (curr != null) {
            len++;
            stack.push(curr);
            curr = curr.next;
        }

        curr = head;
        for (int i = 0; i < len / 2; i++) {
            ListNode next = curr.next;
            ListNode popped = stack.pop();

            curr.next = popped;
            popped.next = next;

            curr = next;
        }

        curr.next = null;
    }
}
