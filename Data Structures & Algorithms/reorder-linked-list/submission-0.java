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
    public void reorderList(ListNode head) {
        ListNode slowPointer = head;
        ListNode fastPointer = head;
        while (fastPointer != null && fastPointer.next != null) {
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next.next;
        }

        ListNode prev = null;
        ListNode temp = slowPointer.next;
        slowPointer.next = null;

        //1. The first half is never cut off. After the reversal, slowPointer.next still points to the first node of the old second half. That node is now the tail of the reversed list. The merge loop can therefore follow a stale link and create a cycle or wrong ordering. Add this after finding the middle:
        while (temp != null) {
            ListNode trail = temp.next;
            temp.next = prev;
            prev = temp;
            temp = trail;
        }
        ListNode firstPointer = head;
        ListNode secondPointer = prev;
       
        while (secondPointer != null) {
            ListNode firstNext = firstPointer.next;
            ListNode secondNext = secondPointer.next;

            firstPointer.next = secondPointer;
            secondPointer.next = firstNext;

            firstPointer = firstNext;
            secondPointer = secondNext;
        }
    }
}
