// Time Complexity : O(n), where n is the number of nodes in the list
// Space Complexity : O(n), for the recursion stack
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach
// To reverse the list, I need every node to point to the one before it.
// I use recursion, passing the current node and the previous node, and I start with prev as null.
// I first go all the way to the end of the list without changing any links, so I don't lose the rest of it.
// When curr becomes null, prev is the last node, so I save it as newhead.
// While the recursion comes back, I set curr.next to prev, which flips one link at a time.
// The original head ends up pointing to null, and I return newhead.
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
    ListNode newhead;
    public ListNode reverseList(ListNode head) {
        ListNode prev=null;
        
        recursive(head,prev);
        return newhead;
    }
    public void recursive(ListNode curr,ListNode prev){
        if(curr==null){
            newhead=prev;
            return;
        }
        recursive(curr.next,curr);
        curr.next=prev;

    }
}
