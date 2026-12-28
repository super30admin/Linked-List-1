// Time Complexity : O(L), where L is the number of nodes in the list
// Space Complexity : O(1)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach
// A linked list doesn't tell me its length, so I first walk through it once and count the nodes.
// If the list is empty or has only one node, removing it leaves nothing, so I return null.
// If n equals the count, the node to remove is the head, so I return head.next.
// Otherwise, the nth node from the end is right after position counter - n from the start.
// I walk a second time and stop at the node just before the one I want to remove.
// I set curr.next to curr.next.next, which skips that node and takes it out of the list.
// Then I return the head.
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
        
        int counter=0;
        ListNode curr=head;
        if(curr==null||curr.next==null && n>=1)return null;
        while(curr!=null){
            counter++;
            curr=curr.next;
        }
        curr=head;

        if(n==counter){
            curr=curr.next;
            head=curr;
            return head;
        }
        int pos=counter-n;
        counter=1;
        while(counter<pos){
            counter++;
            curr=curr.next;
        }
        curr.next=curr.next.next;
        return head;

    }
}
