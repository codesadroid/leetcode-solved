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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        ListNode curr = head;
        ListNode prev = null;
        
        if(head.next == null && n == 1){
            return null;
        }
        for(int i = 0; i<n && temp != null; i++){
            temp = temp.next;
        }
        while(temp != null){
            temp = temp.next;
            prev = curr;
            curr = curr.next;
        }
        if(prev == null){
            head = head.next;
        }
        else{
            prev.next = curr.next;
        }
        return head;
    }
}