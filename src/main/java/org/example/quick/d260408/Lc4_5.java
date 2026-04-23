package org.example.quick.d260408;

import java.util.Arrays;

/*
* https://leetcode.cn/problems/longest-palindromic-substring/description/
*
* 给你一个字符串 s，找到 s 中最长的 回文 子串。

示例 1：

输入：s = "babad"
输出："bab"
解释："aba" 同样是符合题意的答案。
示例 2：

输入：s = "cbbd"
输出："bb"


提示：

1 <= s.length <= 1000
s 仅由数字和英文字母组成
* */
public class Lc4_5 {


    public String longestPalindrome(String s) {
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            String one = palindrome(s, i, i);
            String two = palindrome(s, i, i + 1);
            res = res.length() > one.length() ? res : one;
            res = res.length() > two.length() ? res : two;
        }
        return res;
    }

    //在s中寻找以s[l],s[r]为中心的最长回文字符串
    public String palindrome(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return s.substring(l + 1, r);
    }

    public boolean isPalindrome(String check) {
        int l = 0, r = check.length() - 1;
        while (l < r) {
            if (check.charAt(l++) != check.charAt(r++)) {
                return false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Lc4_5 tmp = new Lc4_5();
        System.out.println("args = " + tmp.longestPalindrome("cbbd"));
    }

}
