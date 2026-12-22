class ListNode{

    int val;
    ListNode next;

     ListNode(int val){
        this.val = val; 
     }

}
class Problem2 {

    public ListNode removeNthFromEnd(ListNode head, int n) {

        if(head == null) return head;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode slow = dummy;
        ListNode fast = dummy;
        int count = 0;

        while(count<=n){
            fast = fast.next;
            count++;
        }

        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        slow.next= slow.next.next;
        return dummy.next;
      
    }
    public static void main(String[] args) {
        Problem2 obj = new Problem2();

        ListNode node = new ListNode(3);
        node.next = new ListNode(5);
        node.next.next = new ListNode(10);
        node.next.next.next = new ListNode(15);
        int n =2;
        ListNode result = obj.removeNthFromEnd(node,2);

        while (result != null) {
        System.out.print(result.val + " ");
        result = result.next;
        }
    }
}
/*Time Complexity:O(n) -> As we are iterating the nodes at once
Space Complexity : O(1)
Approach :

*/