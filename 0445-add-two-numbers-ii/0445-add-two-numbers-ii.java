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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode num1 = null;
        ListNode num2 = null;

        if(l1 == null){
            return l2;
        }
        
        if(l2 == null){
            return l1;
        }

        ListNode curr1 = l1;
        ListNode prev1 = num1;

        ListNode curr2 = l2;
        ListNode prev2 = num2;

        while(curr1 != null){
            ListNode forward1 = curr1.next;
            curr1.next = prev1;

            prev1 = curr1;
            curr1 = forward1;
        }

        while(curr2 != null){
            ListNode forward2 = curr2.next;
            curr2.next = prev2;

            prev2 = curr2;
            curr2 = forward2;
        }

        int carry = 0;

        ListNode ansList = new ListNode(0);

        ListNode temp = ansList;

        while(prev1 != null || prev2 != null || carry != 0){
            int sum = 0;
            int val1 = (prev1 != null) ? prev1.val : 0;
            int val2 = (prev2 != null) ? prev2.val : 0;
            sum = val1 + val2 + carry;
            int digit = sum%10;
            carry = sum/10;
            ListNode outputNode = new ListNode(digit);
            temp.next = outputNode;
            temp = outputNode;
            if (prev1 != null) prev1 = prev1.next;
            if (prev2 != null) prev2 = prev2.next;
        }

        ListNode revans = null;

        ListNode ansCurr = ansList.next;
        ListNode ansPrev = revans;
        
        while(ansCurr != null){
            ListNode ansForward = ansCurr.next;
            ansCurr.next = ansPrev;

            ansPrev = ansCurr;
            ansCurr = ansForward;;
        }

        return ansPrev;
    }
}