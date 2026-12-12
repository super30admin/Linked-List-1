# space Complexity : O(n)  
# Time Complexity : O(n)  
# Did this code successfully run on Leetcode :Yes 

#Intution
#1. We maintain two pointers, `slow` and `fast`(which moves twice as slow), and a `flag`. 
#2. 1st Pass- When both the slow pointer and fast pointer meet, we will set the flag to true( CYcle Found). 
#3. 2nd Pass- When slow is reset and both slow and fast start moving, 
         #where they meet, it is the point of the cycle. 

class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow,fast=head,head
        flag=False
        #if head and head.next is None:
            #return None

        while fast!=None and fast.next!=None:
            slow=slow.next
            fast=fast.next.next
            if slow==fast:
                flag=True
                break
         #slow=a+b
         #fast=a+b+c+b and also fast=2*slow   -> When slow is reset and both slow and fast start moving, 
         #where they meet, it is the point of the cycle. 

        if flag:
            slow=head
            while slow!=fast:
                slow=slow.next
                fast=fast.next
            return fast

        return None

        