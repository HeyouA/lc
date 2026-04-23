package org.example.quick.d260414;

/*
* https://leetcode.cn/problems/container-with-most-water/description/
*
* 给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。

找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。

返回容器可以储存的最大水量。

说明：你不能倾斜容器。



示例 1：



输入：[1,8,6,2,5,4,8,3,7]
输出：49
解释：图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。
示例 2：

输入：height = [1,1]
输出：1


提示：

n == height.length
2 <= n <= 105
0 <= height[i] <= 104
* */
public class Lc2_12 {

    public int maxArea(int[] height) {
        int res = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int min = Math.min(height[i], height[j]);
                res = Math.max(res, min * (j - i));
            }
        }
        return res;
    }

    public int maxArea2(int[] height) {
        int res = 0;
        int l = 0, r = height.length - 1;
        while (l < r) {
            int area = Math.min(height[l], height[r]) * (r - l);
            res = Math.max(res, area);
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Lc2_12 tmp = new Lc2_12();
        int[] tmpArr = {1, 8, 6, 2, 5, 4, 8, 3, 7};//49
//        int[] tmpArr = {1, 1};//1
        System.out.println("args = " + tmp.maxArea2(tmpArr));

    }

}

