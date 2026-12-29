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
        ListNode slowPointer = head;
        ListNode fastPointer = head;
        int length = 0;
        while (length < n) {
            fastPointer = fastPointer.next;
            length++;
        }

        while (fastPointer != null && fastPointer.next != null) {
            slowPointer = slowPointer.next;
            fastPointer = fastPointer.next;
        }
        System.out.println("slowPointer = " + slowPointer.val+ " fastPointer = "+fastPointer);

        if (fastPointer == null) {
           
            return head.next;
        }

        ListNode temp = slowPointer.next;
        slowPointer.next = slowPointer.next.next;
        temp.next = null;
        return head;
    }
}
// class Solution {
//     public ListNode removeNthFromEnd(ListNode head, int n) {
//         ListNode cur = head;
//         List<ListNode> nodeList = new ArrayList();
//         while (cur != null) {
//             nodeList.add(cur);
//             cur = cur.next;
//         }
//         int removeNodeIndex = nodeList.size() - n;
//         if (removeNodeIndex == 0) {
//             return head.next;
//         }

//     //    nodes.get(removeNodeIndex - 1).next = nodes.get(removeNodeIndex + 1);// This line has
//     an issue when the node to be removed is tail node
//          nodeList.get(removeNodeIndex - 1).next = nodeList.get(removeNodeIndex).next;
//          nodeList.get(removeNodeIndex).next = null;
//         return head;
//     }
// }
