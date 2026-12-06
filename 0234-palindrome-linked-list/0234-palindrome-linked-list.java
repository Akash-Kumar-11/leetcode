/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode getMidPoint(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null){
            fast = fast.next;
            if(fast != null){
                fast = fast.next;
                slow=slow.next;
            }
        }

        return slow;
    }

    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!= null){
            ListNode forward = curr.next;
            curr.next = prev;
            prev  = curr;
            curr = forward;
        }

        return prev;
    }
    public boolean isPalindrome(ListNode head) {

        if(head == null){

            return true;
        }

        if(head.next == null){
            return true;
        }
        ListNode list2 = getMidPoint(head);
        ListNode temp = head;
        while(temp.next != list2){
            temp = temp.next;
        }
        temp.next  = null;

        ListNode head2 = reverse(list2);

        while(head!=null && head2 != null){
            if(head.val == head2.val){
                head = head.next;
                head2 = head2.next;
            }else{
                return false;
            }
        }

        return true;

    }
}