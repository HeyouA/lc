package org.example.quick.d260423;

import java.util.Arrays;

/*
* https://leetcode.cn/problems/find-first-and-last-position-of-element-in-sorted-array/description/
*
* 给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。

如果数组中不存在目标值 target，返回 [-1, -1]。

你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。



示例 1：

输入：nums = [5,7,7,8,8,10], target = 8
输出：[3,4]
示例 2：

输入：nums = [5,7,7,8,8,10], target = 6
输出：[-1,-1]
示例 3：

输入：nums = [], target = 0
输出：[-1,-1]


提示：

0 <= nums.length <= 105
-109 <= nums[i] <= 109
nums 是一个非递减数组
-109 <= target <= 109
* */
public class Lc2_34 {

    public int[] searchRange(int[] nums, int target) {
        int[] res = new int[2];
        res[0] = searchLeft(nums, target);
        res[1] = searchRight(nums, target);
        return res;
    }

    public int searchLeft(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] >= target) {
                right = mid - 1;
            }
        }
        if (left < 0 || left >= nums.length) {
            return -1;
        }
        if (nums[left] != target) {
            return -1;
        }
        return left;
    }

    public int searchRight(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            }
        }
        if (right < 0 || right >= nums.length) {
            return -1;
        }
        if (nums[right] != target) {
            return -1;
        }
        return right;
    }


    public static void main(String[] args) {
        Lc2_34 tmp = new Lc2_34();
        int[] arr1 = {5, 7, 7, 8, 8, 10};
        int[] arr2 = {5, 7, 7, 8, 8, 10};
        int[] arr3 = {};
        System.out.println("args = " + Arrays.toString(tmp.searchRange(arr1, 8)));//[3,4]
        System.out.println("args = " + Arrays.toString(tmp.searchRange(arr2, 6)));//[-1,-1]
        System.out.println("args = " + Arrays.toString(tmp.searchRange(arr3, 0)));//[-1,-1]

    }

}

