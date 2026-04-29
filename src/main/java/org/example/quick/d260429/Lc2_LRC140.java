package org.example.quick.d260429;

import org.example.quick.ds.ListNode;

/*
* https://leetcode.cn/problems/lian-biao-zhong-dao-shu-di-kge-jie-dian-lcof/description/
*
* 给定一个头节点为 head 的链表用于记录一系列核心肌群训练项目编号，请查找并返回倒数第 cnt 个训练项目编号对应的节点。



示例 1：

输入：head = [2,4,7,8], cnt = 1
输出：8


提示：

1 <= head.length <= 100
0 <= head[i] <= 100
1 <= cnt <= head.length

* */
public class Lc2_LRC140 {

    public ListNode trainingPlan(ListNode head, int x) {
        ListNode slow = head, fast = head;
        while (x-- > 0 && fast != null) fast = fast.next;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        return slow;
    }


    public static void main(String[] args) {
        int[] arr1 = {2, 4, 7, 8};
        ListNode list1 = ListNode.arrayToList(arr1);
        Lc2_LRC140 tmp = new Lc2_LRC140();
        System.out.println("res = " + tmp.trainingPlan(list1, 1));
    }

}

