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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1)
            return head;

        ListNode dummy = new ListNode(0, head);
        ListNode beforeGroup = dummy;

        while(true){
            ListNode groupEnd = beforeGroup;

            for(int i = 0 ; i < k; i++){
                groupEnd = groupEnd.next;
                if(groupEnd == null){
                    return dummy.next;
                }
            }

                ListNode groupStart = beforeGroup.next;
                ListNode afterGroup = groupEnd.next;

                ListNode prev = afterGroup;
                ListNode curr = groupStart;
                while(curr != afterGroup){
                    ListNode next = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = next;
                }
            beforeGroup.next = groupEnd;
            beforeGroup = groupStart;
        }
    }
}
