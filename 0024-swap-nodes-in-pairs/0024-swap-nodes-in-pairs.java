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
        
        if(head == null || head.next == null)
        return head;

        ListNode p0 = null;
        ListNode p1 = head;
        ListNode p2 = head.next;
        ListNode p3 = null;
        while(p1 != null && p2 != null){
            p3 = p2.next;
            p2.next = p1;
            p1.next = p3;

            if(p0 == null){
                head = p2;
            }
            else{
                p0.next = p2;
            }

            p0 =  p1;
            p1 = p3;

            if(p1 != null){
                p2 = p1.next;
            }
        }
        return head;
    }
}