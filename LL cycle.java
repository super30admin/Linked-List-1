// Time Complexity : O(n), where n is the number of nodes in the list
// Space Complexity : O(1)
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : No problems faced


// Your code here along with comments explaining your approach
// I need to find the node where the cycle begins, without storing the nodes I have visited.
// I use two pointers: slow moves one step at a time and fast moves two.
// If there is a cycle, fast will catch up with slow inside it, and I stop there.
// If fast reaches null, the list has no cycle, so I return null.
// The distance from the head to the cycle start matches the distance from the meeting point to it, plus any full loops.
// So I move slow back to the head and keep fast at the meeting point.
// Now I move both one step at a time, and the node where they meet is the start of the cycle.
/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast)break;
        }
        if(fast==null ||fast.next==null){
            return null;
        }
        slow=head;
        while(slow!=fast){
            slow=slow.next;
            fast=fast.next;
        }
        return slow;

    }
}
