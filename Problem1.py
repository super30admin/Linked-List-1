# Time Complexity : O(n)
# Space Complexity : O(1)
# Did this code successfully run on Leetcode : Yes
# Any problem you faced while coding this : No
#Approach: 1. Use three pointers, prev to keep track of previous node, curr for iterating through the linked list and nextNode to store the curr.next pointer.
#          2. At each curr node, save its next pointer, change its next pointer to point to the prev node.
#          3. Move prev to curr node for next node to point to it and moce the curr pointer to the saved nextNode.

# Definition for singly-linked list.
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next
class Solution:
    def reverseList(self, head: ListNode | None) -> ListNode | None:

        curr = head
        prev = None

        while curr:
            nextNode = curr.next
            curr.next = prev
            prev = curr
            curr = nextNode
        
        return prev
