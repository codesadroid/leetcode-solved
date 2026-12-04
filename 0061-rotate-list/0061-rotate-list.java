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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode curr = head;
        if (k == 0 || head == null){
            return head;
        }
        int count = 1; ListNode prev = null;
        while(curr.next != null){
            count++;
            curr = curr.next;
        }
        k = k % count;
        if(k == 0){
            return head;
        }
        curr.next = head;
        int steps = count-k-1;
        ListNode temp = head;
        for(int i = 0; i < steps; i++){
            temp = temp.next;
        }
        ListNode newHead = temp.next;
        temp.next = null;
        return newHead;
        
    }
}