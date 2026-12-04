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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode c1 = l1, c2 = l2;
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        int carry = 0;
        while(c1 != null && c2 != null){
            int sum = c1.val + c2.val + carry;
            curr.next = new ListNode(sum%10);
            carry = sum/10;
            curr = curr.next;
            c1 = c1.next;
            c2 = c2.next;
        }
        while(c1 != null){
            int sum = c1.val + carry;
            curr.next = new ListNode(sum%10);
            carry = sum/10;
            curr = curr.next;
            c1 = c1.next;
        }
        while(c2 != null){
            int sum = c2.val + carry;
            curr.next = new ListNode(sum%10);
            carry = sum/10;
            curr = curr.next;
            c2 = c2.next;
        }
        ListNode ans = dummy.next;
        if(carry != 0){
            ListNode temp = new ListNode(carry);
            ListNode t = ans;
            while(t.next != null){
                t = t.next;
            }
            t.next = temp;
        }
        return ans;
    }
}