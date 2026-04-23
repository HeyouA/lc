package org.example.quick.d260401;

import org.example.quick.ds.ListNode;

import java.util.Arrays;

/*
https://leetcode.cn/problems/remove-duplicates-from-sorted-list/description/

给定一个已排序的链表的头 head ， 删除所有重复的元素，使每个元素只出现一次 。返回 已排序的链表 。



示例 1：


输入：head = [1,1,2]
输出：[1,2]
示例 2：


输入：head = [1,1,2,3,3]
输出：[1,2,3]


提示：

链表中节点数目在范围 [0, 300] 内
-100 <= Node.val <= 100
题目数据保证链表已经按升序 排列
 */
public class Lc83 {

    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur = head;
        //1->1->2->3->3
        while (cur.next != null) {
            if (cur.val == cur.next.val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }

    public static void main(String[] args) {
        //1->1->2->3->3
        Lc83 tmp = new Lc83();
        ListNode param = new ListNode(1, new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(3)))));
        System.out.println("before = " + param);
        System.out.println("after = " + tmp.deleteDuplicates(param));
    }

}
