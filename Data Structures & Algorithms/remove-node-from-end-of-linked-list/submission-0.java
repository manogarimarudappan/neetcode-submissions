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
        ListNode cur = head;
        List<ListNode> nodeList = new ArrayList();
        while (cur != null) {
            nodeList.add(cur);
            cur = cur.next;
        }
        int removeNodeIndex = nodeList.size() - n;
        if (removeNodeIndex == 0) {
            return head.next;
        }

    //    nodes.get(removeNodeIndex - 1).next = nodes.get(removeNodeIndex + 1);// This line has an issue when the node to be removed is tail node
         nodeList.get(removeNodeIndex - 1).next = nodeList.get(removeNodeIndex).next;
         nodeList.get(removeNodeIndex).next = null;
        return head;
    }
}
