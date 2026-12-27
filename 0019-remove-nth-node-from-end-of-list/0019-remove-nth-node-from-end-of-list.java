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
        if(head == null){
            return null;
        }

        ListNode temp = head;
        ListNode prev=null;
        int count =0;

        while(temp != null){
            count++;
            temp=temp.next;
        }
        
        temp= head;
        int target=count-n;
        int x=0;
        if(target==0){
            head=head.next;
            return head;
        }
        while(temp!=null){
            if(x==target){
                prev.next=temp.next;
                break;
            }
            x++;
            prev=temp;
            temp=temp.next;
        }
        return head;
    }
}