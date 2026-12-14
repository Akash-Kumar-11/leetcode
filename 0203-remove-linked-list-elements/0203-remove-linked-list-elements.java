class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        ListNode prev = dummy;
        ListNode curr = head;
        
        while (curr != null) {
            if (curr.val == val) {
                prev.next = curr.next; // Skip the node
            } else {
                prev = curr;           // Advance prev only if we keep curr
            }
            curr = curr.next;          // Always advance curr
        }
        
        return dummy.next;
    }
}
