class Solution:
    def reverseList(self, head):
        # I use two pointers to reverse the links one by one.
        # I keep track of the previous node and change the current node's next pointer to point backward.
        # I continue until I reach the end and return the previous node as the new head.

        prev = None
        curr = head

        while curr:
            next_node = curr.next
            curr.next = prev
            prev = curr
            curr = next_node

        return prev


# Time Complexity: O(n) - We visit each node once.
# Space Complexity: O(1) - Only a few pointers are used.