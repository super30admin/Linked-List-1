#Problem 2

# Create a dummy node pointing to the head. It helps handle deletion of the first node.
# Set two pointers:left at dummy and right at head.
# Move right forward n steps.
# Move both pointers until right reaches the end.
# Now left.next is the node to delete → skip it by doing left.next = left.next.next.
# Return dummy.next as the updated head.

#T: O(n)
#S: O(1)

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        dummy = ListNode(0)
        dummy.next = head
        left, right = dummy, head

        while n > 0:
            right = right.next
            n -= 1

        while right:
            left = left.next
            right = right.next

        left.next = left.next.next

        return dummy.next