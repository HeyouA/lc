package org.example.quick.d260413;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
* https://leetcode.cn/problems/4sum/description/
*
* 给你一个由 n 个整数组成的数组 nums ，和一个目标值 target 。请你找出并返回满足下述全部条件且不重复的四元组 [nums[a], nums[b], nums[c], nums[d]] （若两个四元组元素一一对应，则认为两个四元组重复）：

0 <= a, b, c, d < n
a、b、c 和 d 互不相同
nums[a] + nums[b] + nums[c] + nums[d] == target
你可以按 任意顺序 返回答案 。



示例 1：

输入：nums = [1,0,-1,0,-2,2], target = 0
输出：[[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
示例 2：

输入：nums = [2,2,2,2,2], target = 8
输出：[[2,2,2,2]]


提示：

1 <= nums.length <= 200
-109 <= nums[i] <= 109
-109 <= target <= 109
* */
public class Lc1_18 {

    public List<List<Integer>> fourSum(int[] nums, int target) {
        //排序
        Arrays.sort(nums);
        System.out.println("args = " + Arrays.toString(nums));
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;//去重
            //求三数之和为target - num[i]
            for (int j = i + 1; j < nums.length; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;//去重
                int l = j + 1, r = nums.length - 1;
                while (l < r) {
                    //防止int溢出
                    long sum = (long)nums[l] + nums[r] + nums[i] + nums[j];
                    if (sum == target) {
                        res.add(Arrays.asList(nums[l++], nums[r--], nums[i], nums[j]));
                        while (l < r && nums[l] == nums[l - 1]) l++;//去重
                    } else if (sum > target) {
                        r--;
                    } else {
                        l++;
                    }
                }
            }

        }
        return res;
    }

    public static void main(String[] args) {
        Lc1_18 tmp = new Lc1_18();
//        int[] tmpArr = {-1, 0, 1, 2, -1, -4};
//        //[[-4,0,1,2],[-1,-1,0,1]]
//        System.out.println("args = " + tmp.fourSum(tmpArr, -1));

        int[] tmpArr2 = {1000000000,1000000000,1000000000,1000000000};
        System.out.println("args = " + tmp.fourSum(tmpArr2, -294967296));
    }

}
