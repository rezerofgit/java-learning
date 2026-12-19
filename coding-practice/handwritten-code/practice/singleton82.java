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
        // 虚拟头节点，简化头节点可能被删除的情况
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            // 发现重复元素
            if (prev.next.val == prev.next.next.val) {
                int dupVal = prev.next.val;
                // 跳过所有值为 dupVal 的节点
                while (prev.next != null && prev.next.val == dupVal) {
                    prev.next = prev.next.next;
                }
            } else {
                // 无重复，prev 正常前进
                prev = prev.next;
            }
        }
        return dummy.next;
    }
}