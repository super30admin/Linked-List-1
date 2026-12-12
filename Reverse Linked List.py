#Problem 1

# prev = null, curr = head
# While curr exists:
# Save the next node: temp = curr.next
# Reverse the pointer: curr.next = prev
# Move prev to curr
# Move curr to temp
# When the loop ends, prev is the new head of the reversed list.
# Return prev.

#T: O(n)
#S: O(1)


# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def reverseList(self, head: ListNode | None) -> ListNode | None:
        curr = head
        prev = None

        while curr:
            temp = curr.next
            curr.next = prev
            prev = curr
            curr = temp

        return prev