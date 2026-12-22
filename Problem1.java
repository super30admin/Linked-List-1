
class ListNode{

    int val;
    ListNode next;

     ListNode(int val){
        this.val = val; 
     }

}

class Problem1 {

    public ListNode reverseList(ListNode head) {
        if(head == null) return head;

      
        ListNode curr = head;
        ListNode prev = null;

        while(curr!=null){

            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
    public static void main(String[] args) {
        Problem1 obj = new Problem1();

        ListNode node = new ListNode(3);
        node.next = new ListNode(5);
        node.next.next = new ListNode(10);
        node.next.next.next = new ListNode(15);
        ListNode result = obj.reverseList(node);

        while (result != null) {
        System.out.print(result.val + " ");
        result = result.next;
        }
    }
}

/*Time Complexity: O(n) -> we are traversing through all the nodes once 
Space Complexity: O(1) -> we are creating 3 seperate listnodes, we are just doing swappimg here.
Approach : we just need to remove the link to the next node and attach it to the previous node then
the linked list will become reverse. But before removing linke we need to make sure we should not 
loose track of next node so three seperate dummy listnodes are created and 1 pointed to head and
other pointed to null and other pointed to next node of current. 
  */