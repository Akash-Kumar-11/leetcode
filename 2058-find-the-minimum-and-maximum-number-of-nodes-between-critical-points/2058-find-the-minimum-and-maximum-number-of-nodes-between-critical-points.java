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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        if(head == null){
            return new int[]{-1,-1};
        }
       
        ListNode curr = head.next;
        ListNode prev = head;
        int i = 2;
        List<Integer> criticalPoints = new ArrayList<>();

        while(curr != null && curr.next != null){
            if(curr.val > prev.val && curr.val > curr.next.val){
                criticalPoints.add(i);
            }
            if(curr.val < prev.val && curr.val < curr.next.val){
                criticalPoints.add(i);
            }
            prev = curr;
            curr = curr.next;
            i++;
        }

        if(criticalPoints.size() < 2){
            return new int[]{-1,-1};
        }
        int min = Integer.MAX_VALUE;

        for(int idx = 1; idx < criticalPoints.size(); idx++){
            min = Math.min(min,criticalPoints.get(idx) - criticalPoints.get(idx-1));
        }

        int max = criticalPoints.get(criticalPoints.size()-1) - criticalPoints.get(0);

        return new int[]{min, max};
    }
}