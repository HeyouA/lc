package org.example.quick.d260428;

import java.util.Arrays;
import java.util.Random;

/*
* https://leetcode.cn/problems/random-pick-index/description/
*
* 给你一个可能含有 重复元素 的整数数组 nums ，请你随机输出给定的目标数字 target 的索引。你可以假设给定的数字一定存在于数组中。

实现 Solution 类：

Solution(int[] nums) 用数组 nums 初始化对象。
int pick(int target) 从 nums 中选出一个满足 nums[i] == target 的随机索引 i 。如果存在多个有效的索引，则每个索引的返回概率应当相等。


示例：

输入
["Solution", "pick", "pick", "pick"]
[[[1, 2, 3, 3, 3]], [3], [1], [3]]
输出
[null, 4, 0, 2]

解释
Solution solution = new Solution([1, 2, 3, 3, 3]);
solution.pick(3); // 随机返回索引 2, 3 或者 4 之一。每个索引的返回概率应该相等。
solution.pick(1); // 返回 0 。因为只有 nums[0] 等于 1 。
solution.pick(3); // 随机返回索引 2, 3 或者 4 之一。每个索引的返回概率应该相等。


提示：

1 <= nums.length <= 2 * 104
-231 <= nums[i] <= 231 - 1
target 是 nums 中的一个整数
最多调用 pick 函数 104 次
* */
public class Lc4_398 {

    int[] nums;
    Random random;

    public Lc4_398(int[] nums) {
        this.random = new Random();
        this.nums = nums;
    }

    //蓄水池抽样
    public int pick(int target) {
        int idx = 0, res = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target && random.nextInt(++idx) == 0) {
                res = i;
            }
        }
        return res;
    }


    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 3, 3};
        Lc4_398 tmp = new Lc4_398(arr1);
        for (int i = 0; i < 10; i++) {
            System.out.println("res = " + tmp.pick(3));
        }
    }

}

