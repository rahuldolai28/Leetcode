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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0,head);
        ListNode prev = dummy;
        ListNode first = dummy.next;
        ListNode second = null;
        if(first != null) {
            second = first.next;
        }
        while(prev!= null && first != null && second != null){
            ListNode next = second.next;

            prev.next = second;
            second.next = first;
            first.next = next;

            prev = first;
            first = next;
            if( next != null ){
                second = next.next;
            }else{
                second = null;
            }
        }
        return dummy.next;
    }
}