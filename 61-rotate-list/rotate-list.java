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
         if (head == null || head.next == null || k == 0) {
            return head;
        }
        ListNode last=head;
        int n=1;
        while(last.next!=null){
            n++;
            last=last.next;
        }

        k=k%n;
        if(k==0){
            return head;
        }
    ListNode tem=head;
    int c=1;
    while(tem!=null){
        if(c==(n-k)){
            break;
        }
        c++;
        tem=tem.next;
    
    }

    last.next=head;
    ListNode res=tem.next;
    tem.next=null;
    return res;
    }
}