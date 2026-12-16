# Time Complexity : O(n)
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No
#Approach: 1. Use a slow and fast pointer, during the first fast move the fast pointer twice as fast as slow.
#          2. If fast or fast.next hits None that means there is no cycle and we can return None.
#          3. Else, if a cycle is found, we reset one of the pointer to restart from the head and when both pointers meets thats the node where cycle begins.

# Definition for singly-linked list.
class ListNode:
    def __init__(self, x):
        self.val = x
        self.next = None

class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return None

        slow = fast = head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next
            if slow == fast:
                slow = head
                break
        if not fast or not fast.next:
            return None

        while slow != fast:
            slow = slow.next
            fast = fast.next
        
        return slow