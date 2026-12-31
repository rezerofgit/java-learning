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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        // 虚拟头节点，简化 left = 1 的边界情况
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 1. 将 prev 移动到 left 的前一个节点
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // 2. 头插法反转 [left, right] 区间
        ListNode curr = prev.next;
        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;
            curr.next = next.next;     // curr 跳过 next
            next.next = prev.next;     // next 插到 prev 后面
            prev.next = next;          // 更新 prev.next
        }

        return dummy.next;
    }
}