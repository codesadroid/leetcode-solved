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
    public ListNode oddEvenList(ListNode head) {
        if(head == null){
            return null;
        }
        ListNode oddStart = null;
        ListNode oddEnd = null;
        ListNode evenStart = null;
        ListNode evenEnd = null;
        ListNode temp;
        ListNode nextNode;
        int i = 1;
        for(temp = head; temp != null; temp = temp.next){
            if(i%2 != 0){
                if(oddStart == null){
                    oddStart = temp;
                    oddEnd = temp;
                }
                else{
                    oddEnd.next = temp;
                    oddEnd = oddEnd.next;
                }
            }
            else{
                if(evenStart == null){
                    evenStart = temp;
                    evenEnd = temp;
                }
                else{
                    evenEnd.next = temp;
                    evenEnd = evenEnd.next;
                }
            }
            i++;
        }
        oddEnd.next = evenStart;
        if(evenEnd != null){
            evenEnd.next = null;
        }
        return oddStart;
    }
}