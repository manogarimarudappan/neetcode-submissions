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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode newList = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val >= list2.val) {
                newList.next = list2;
                list2 = list2.next;
                newList = newList.next;
            } else {
                newList.next = list1;
                list1 = list1.next;
                newList = newList.next;
            }
        }
        newList.next = (list1 != null)
            ? list1
            : list2; // After the loop, at most one list is non-null. If list1 has leftover nodes,
                     // the first line attaches them. The second line then runs and sets
                     // newList.next = null, because list2 is null. That drops the remaining nodes.
        return dummy.next;
    }
}