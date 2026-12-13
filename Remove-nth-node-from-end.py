# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        dummy=ListNode(-1)
        dummy.next=head
        count=0
        slow=fast=dummy
        while count<=n:
            fast=fast.next
            count+=1
        while fast is not None:
            slow=slow.next
            fast=fast.next
        temp=slow.next
        slow.next=slow.next.next
        temp.next=None
        return dummy.next



        