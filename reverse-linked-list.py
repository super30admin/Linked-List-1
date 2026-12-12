# space Complexity : O(n)  
# Time Complexity : O(1)  
# Did this code successfully run on Leetcode :Yes 

#Intution
#1. Remember the next pointer. 
#2. Then reverse the node at each point till end. 

class Solution:
    def reverseList(self, head: ListNode | None) -> ListNode | None:
        prev,curr=None,head

        while curr:
            temp=curr.next
            curr.next=prev
            prev=curr
            curr=temp
        return prev