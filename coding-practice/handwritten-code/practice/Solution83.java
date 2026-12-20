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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;

        // 遍历链表，遇到重复节点就跳过
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                current.next = current.next.next; // 跳过重复节点，保留 current
            } else {
                current = current.next; // 无重复，正常前进
            }
        }
        return head;
    }
}