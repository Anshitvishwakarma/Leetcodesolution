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
    public ListNode deleteDuplicates(ListNode head) {
 
ListNode i=head;
ListNode j=null;
while( i!=null){
    if(i.next!=null && i.val==i.next.val){
        int v=i.val;



      while(i!=null && i.val==v){
        i=i.next;
      }
        if(j!=null){
            j.next=i;
        }else{
            head=i;
        }
      



      
    }else{
       j=i;
       i=i.next;
    }
}
return head;
    }
}