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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode before = dummy;

        ListNode curr = dummy.next;
        ListNode prev = null;
        ListNode next;
        ListNode temp = null;

        while (curr != null) {
            int i;
            for (i = 0; i < k && curr != null; i++) {
                if (prev == null)
                    temp = curr;

                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            if (i != k) { //backtrack
                curr = prev;
                prev = null;
                while(curr != null){
                    next = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = next;
                }
            } 
                before.next = prev;
                before = temp;
                prev = null;
            

        }
        return dummy.next;
    }
}