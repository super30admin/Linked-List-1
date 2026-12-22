
/*TimeComplexity: O(n) + O(n) = O(n) -> For finding cycle and for finding the starting point of cycle.
Space Complexity : O(1) ->No extra space has been used here.
Approach :We use floyds cycle detection algorithm here. First we neeed to check whether it has a 
cycle or not, if it doesnot have we need to return null else we need to again make 1 pointer to 
move to head and traverse eacg pointers 1 step ahed parallely , the starting point would be when
both pointers meet.
*/ 
class ListNode{

    int val;
    ListNode next;

     ListNode(int val){
        this.val = val; 
     }

}

public class Problem3 {
    public ListNode detectCycle(ListNode head) {

        ListNode slowPtr = head;
        ListNode fastPtr = head;
        boolean hasCycle = false;

        while(fastPtr!=null && fastPtr.next!=null){
            slowPtr= slowPtr.next;
            fastPtr = fastPtr.next.next;
            if(slowPtr == fastPtr){
                hasCycle = true;
                break;
            }
        }

        if(!hasCycle) return null;

        slowPtr = head;

        while(slowPtr!=fastPtr){

            slowPtr = slowPtr.next;
            fastPtr = fastPtr.next;
        }
        return slowPtr; 
    }

    public static void main(String[] args) {

    Problem3 obj = new Problem3();

    ListNode head = new ListNode(3);
    head.next = new ListNode(2);
    head.next.next = new ListNode(0);
    head.next.next.next = new ListNode(-4);
    head.next.next.next.next = head.next;

    ListNode result = obj.detectCycle(head);

    if (result != null) {
        System.out.println("Cycle starts at: " + result.val);
    } else {
        System.out.println("No cycle exists");
    }
}
}

