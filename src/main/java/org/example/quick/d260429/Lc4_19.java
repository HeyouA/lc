package org.example.quick.d260429;

import org.example.quick.ds.ListNode;

/*
* https://leetcode.cn/problems/remove-nth-node-from-end-of-list/description/
*
* 给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。



示例 1：


输入：head = [1,2,3,4,5], n = 2
输出：[1,2,3,5]
示例 2：

输入：head = [1], n = 1
输出：[]
示例 3：

输入：head = [1,2], n = 1
输出：[1]


提示：

链表中结点的数目为 sz
1 <= sz <= 30
0 <= Node.val <= 100
1 <= n <= sz


进阶：你能尝试使用一趟扫描实现吗？
* */
public class Lc4_19 {

    public ListNode removeNthFromEnd(ListNode head, int n) {
        //找到倒数N+1个结点
        ListNode dummy = new ListNode(-1, head);
        ListNode pre = dummy, cur = dummy.next;
        while (n-- > 0 && cur != null) cur = cur.next;
        while (cur != null) {
            pre = pre.next;
            cur = cur.next;
        }
        pre.next = pre.next.next;
        return dummy.next;
    }


    public static void main(String[] args) {
        Lc4_19 tmp = new Lc4_19();
        int[] arr1 = {1, 2, 3, 4, 5};
        ListNode list1 = ListNode.arrayToList(arr1);
        System.out.println("res = " + tmp.removeNthFromEnd(list1, 2));//输出：[1,2,3,5]

        int[] arr2 = {1};
        ListNode list2 = ListNode.arrayToList(arr2);
        System.out.println("res = " + tmp.removeNthFromEnd(list2, 1));//输出：[]

        int[] arr3 = {1, 2};
        ListNode list3 = ListNode.arrayToList(arr3);
        System.out.println("res = " + tmp.removeNthFromEnd(list3, 1));//输出：[1]

    }

}

