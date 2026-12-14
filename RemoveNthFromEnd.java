// Time Complexity :O(N)
// Space Complexity :O(1)
// Did this code successfully run on Leetcode :Yes
// Any problem you faced while coding this :No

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
        ListNode dummy = new ListNode(0, head);
        //add first pointer to dummy node
        ListNode first = dummy;
        ListNode second = head;

        //move the second pointer n steps
        while(n > 0){
            second = second.next;
            n--;
        }
        //till second pointer reaches null
        while (second != null){
            first = first.next;
            second = second.next;
        }

        //delete the nth node the next node from first
        first.next = first.next.next;
        return dummy.next;

    }
}