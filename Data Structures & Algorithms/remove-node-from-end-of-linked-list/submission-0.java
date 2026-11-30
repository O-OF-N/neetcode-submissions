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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode result = head;
        ListNode priorNode = head;
        ListNode currNode = head;
        int curr = 0;
        while(currNode!=null) {
            if(curr>n) {
                priorNode = priorNode.next;
                System.out.println(priorNode.val);
            }
            currNode = currNode.next;
            curr++;
        }
        if(n==curr) {
            return result.next;
        }
        ListNode nextNode = priorNode.next;
        ListNode nextNode1 = nextNode.next;
        priorNode.next = nextNode1;
        return result;
    }
}
