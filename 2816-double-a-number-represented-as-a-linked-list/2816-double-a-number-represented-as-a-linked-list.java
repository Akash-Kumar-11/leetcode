class Solution {
    public ListNode doubleIt(ListNode head) {
        // If the first digit is >= 5, doubling will create a new leading 1
        if (head.val >= 5) {
            head = new ListNode(0, head);
        }
        
        ListNode curr = head;
        while (curr != null) {
            // Double the current digit and keep only the ones place
            curr.val = (curr.val * 2) % 10;
            
            // If the next digit is >= 5, it will generate a carry of 1
            if (curr.next != null && curr.next.val >= 5) {
                curr.val += 1;
            }
            
            curr = curr.next;
        }
        
        return head;
    }
}
