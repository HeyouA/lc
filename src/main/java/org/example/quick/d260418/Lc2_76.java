package org.example.quick.d260418;

import java.util.*;

/*
* https://leetcode.cn/problems/minimum-window-substring/description/
*
* 给定两个字符串 s 和 t，长度分别是 m 和 n，返回 s 中的 最短窗口 子串，使得该子串包含 t 中的每一个字符（包括重复字符）。如果没有这样的子串，返回空字符串 ""。

测试用例保证答案唯一。



示例 1：

输入：s = "ADOBECODEBANC", t = "ABC"
输出："BANC"
解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
示例 2：

输入：s = "a", t = "a"
输出："a"
解释：整个字符串 s 是最小覆盖子串。
示例 3:

输入: s = "a", t = "aa"
输出: ""
解释: t 中两个字符 'a' 均应包含在 s 的子串中，
因此没有符合条件的子字符串，返回空字符串。


提示：

m == s.length
n == t.length
1 <= m, n <= 105
s 和 t 由英文字母组成


进阶：你能设计一个在 O(m + n) 时间内解决此问题的算法吗？
* */
public class Lc2_76 {


    public String minWindow2(String S, String t) {
        int[] diff = new int[128]; // 窗口每种字母个数 - t 每种字母个数
        int kinds = 0;
        for (char c : t.toCharArray()) {
            if (diff[c] == 0) {
                kinds++; // 统计 t 有多少个不同的字母
            }
            diff[c]--;
        }

        char[] s = S.toCharArray();
        int m = s.length;
        int ansLeft = -1;
        int ansRight = m;
        int geCnt = 0; // 窗口内有 geCnt 种字母的出现次数 >= t 中相应字母的出现次数
        int left = 0;

        for (int right = 0; right < m; right++) { // 移动子串右端点
            char c = s[right]; // 右端点字母
            diff[c]++; // 右端点字母移入子串
            if (diff[c] == 0) { // 原来窗口内 c 的出现次数比 t 的少，现在一样多
                geCnt++; // 从 < 变成 >=
            }

            while (geCnt == kinds) { // 涵盖：所有字母的出现次数都是 >=
                if (right - left < ansRight - ansLeft) { // 找到更短的子串
                    ansLeft = left; // 记录此时的左右端点
                    ansRight = right;
                }

                char x = s[left]; // 左端点字母
                if (diff[x] == 0) {
                    // x 移出窗口之前，检查出现次数，
                    // 如果窗口内 x 的出现次数和 t 一样，
                    // 那么 x 移出窗口后，窗口内 x 的出现次数比 t 的少
                    geCnt--; // 从 >= 变成 <
                }
                diff[x]--; // 左端点字母移出子串
                left++;
            }
        }

        return ansLeft < 0 ? "" : S.substring(ansLeft, ansRight + 1);
    }

    public String minWindow(String s, String t) {
        String res = "";
        if (s.length() < t.length()) return res;
        //记录t中的字符同频次
        Map<Character, Integer> tCnt = new HashMap();
        for (char c : t.toCharArray()) {
            tCnt.put(c, tCnt.getOrDefault(c, 0) + 1);
        }
        //滑动窗口
        int left = 0, winCnt = 0;
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            if (tCnt.containsKey(rightChar)) {
                tCnt.put(rightChar, tCnt.get(rightChar) - 1);
                if (tCnt.get(rightChar) == 0) {
                    winCnt++;
                }
            }
            char leftChar = s.charAt(left);
            while (left < right && !tCnt.containsKey(leftChar)) {
                left++;
            }
            while (tCnt.containsKey(rightChar) && tCnt.get(rightChar) < 0) {

            }
            if (winCnt == tCnt.size()) {
                if (res.length() == 0 || right - left + 1 < res.length()) {
                    res = s.substring(left, right + 1);
                    left++;
                    winCnt--;
                }
            }
        }
        return res;
    }



    public static void main(String[] args) {
        Lc2_76 tmp = new Lc2_76();
        System.out.println("args = " + tmp.minWindow("EADOBECODEBANC", "ABC"));//输出："BANC"
        System.out.println("args = " + tmp.minWindow("a", "aa"));//输出：""

    }

}

