class Solution:
    def detectCycle(self, head):
        # I use slow and fast pointers to check if the linked list has a cycle.
        # If they meet, I move one pointer back to the head and keep both moving one step at a time.
        # The point where they meet again is the starting node of the cycle.

        slow = head
        fast = head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

            if slow == fast:
                slow = head

                while slow != fast:
                    slow = slow.next
                    fast = fast.next

                return slow

        return None


# Time Complexity: O(n) - The pointers move through the list at most a linear number of steps.
# Space Complexity: O(1) - Only two pointers are used.