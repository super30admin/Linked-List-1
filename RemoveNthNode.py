class Solution:
    def removeNthFromEnd(self, head, n):
        # I use a dummy node to handle cases where the head itself needs to be removed.
        # I move the fast pointer n steps ahead, then move both pointers together.
        # When the fast pointer reaches the end, I remove the node next to the slow pointer.

        dummy = ListNode(0)
        dummy.next = head

        slow = dummy
        fast = dummy

        for _ in range(n):
            fast = fast.next

        while fast.next:
            slow = slow.next
            fast = fast.next

        slow.next = slow.next.next

        return dummy.next


# Time Complexity: O(n) - We go through the linked list once.
# Space Complexity: O(1) - Only a few pointers are used.