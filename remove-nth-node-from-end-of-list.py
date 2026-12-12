# space Complexity : O(n)  
# Time Complexity : O(1)  
# Did this code successfully run on Leetcode :Yes 

class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        #Intutuion
        #1.first pass, we will find the total number of nodes in the linked list
        #2. Before second pass, we will initialize `prev`, storing the current value. 
        #2. Second pass: we will find the (c - n)th element and update the `prev.next` to curr.next. 
        curr=head
        c=0
        while curr:
            c+=1
            curr=curr.next

        k=0
        prev=None
        curr=head
        #2nd pass
        while curr:
            if k==(c-n):
                if prev is None:        #remove starting node
                    return head.next
                prev.next=curr.next
                break
            prev,curr=curr,curr.next
            k+=1
        return head



# space Complexity : O(n)  
# Time Complexity : O(1)  
# Did this code successfully run on Leetcode :Yes 
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:
        #Intution
        #1. Slow and fast pointers ->First, Move the fast pointer till n+1 places
        #2. Then start moving both slow and fast. When fast touches null, remove the next element to slow. 
        #3. Create a dummy node in case we need to remove the head, since we might reach a null pointer exception. 
        #if head==None:
        #    return None
        dummy=ListNode(-1)
        dummy.next=head
        slow,fast=dummy,dummy
        c=0
        while(c<=n):  #equal to, because we need n + 1 
            c+=1
            fast=fast.next
        
        while (fast!=None):
            slow=slow.next
            fast=fast.next
            
        slow.next=slow.next.next

        return dummy.next