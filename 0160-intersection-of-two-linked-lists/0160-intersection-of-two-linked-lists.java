/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        ListNode tempa = a;
        ListNode tempb = b;
        int counta= 0, countb= 0;
        while(tempa != null){
            counta++;
            tempa = tempa.next;
        }
        while(tempb != null){
            countb++;
            tempb = tempb.next;
        }
        tempa = a; tempb = b;
        if(counta > countb){
            int skip = counta - countb;
            for(int i = 0; i<skip; i++){
                tempa = tempa.next;
            }
        }
        else{
            int skip = countb - counta;
            for(int i = 0; i<skip; i++){
                tempb = tempb.next;
            }
        }
        while(tempa != null && tempb != null){
            if(tempa == tempb){
                return tempa;
            }
            tempa=tempa.next;
            tempb=tempb.next;
        }
        return null;
    }
}