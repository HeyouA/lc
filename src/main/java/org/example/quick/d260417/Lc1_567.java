package org.example.quick.d260417;

import java.util.HashMap;
import java.util.Map;

/*
* https://leetcode.cn/problems/permutation-in-string/description/
*
* 给你两个字符串 s1 和 s2 ，写一个函数来判断 s2 是否包含 s1 的 排列。如果是，返回 true ；否则，返回 false 。

换句话说，s1 的排列之一是 s2 的 子串 。



示例 1：

输入：s1 = "ab" s2 = "eidbaooo"
输出：true
解释：s2 包含 s1 的排列之一 ("ba").
示例 2：

输入：s1= "ab" s2 = "eidboaoo"
输出：false


提示：

1 <= s1.length, s2.length <= 104
s1 和 s2 仅包含小写字母
* */
public class Lc1_567 {

    public boolean checkInclusionOffcial(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        //记录s1的字符和频次
        int[] s1Cnt = new int[26];
        for (char c : s1.toCharArray()) {
            s1Cnt[c - 'a']++;
        }
        //滑动窗口
        for (int left = 0, right = 0; right < s2.length(); right++) {
            s1Cnt[s2.charAt(right) - 'a']--;
            while (s1Cnt[s2.charAt(right) - 'a'] < 0) {
                s1Cnt[s2.charAt(left) - 'a']++;
                left++;
            }
            if (right - left + 1 == s1.length()) {
                return true;
            }
        }
        return false;
    }

    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        //记录s1的字符和次数
        Map<Character, Integer> s1Cnt = new HashMap<>();
        for (Character c : s1.toCharArray()) {
            s1Cnt.put(c, s1Cnt.getOrDefault(c, 0) + 1);
        }
        //滑动窗口
        for (int left = 0, right = 0; right < s2.length(); right++) {
            //当前字符减一
            s1Cnt.put(s2.charAt(right), s1Cnt.getOrDefault(s2.charAt(right), 0) - 1);
            while (s1Cnt.getOrDefault(s2.charAt(right), 0) < 0) {
                s1Cnt.put(s2.charAt(left), s1Cnt.get(s2.charAt(left)) + 1);
                left++;
            }
            if (right - left + 1 == s1.length()) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Lc1_567 tmp = new Lc1_567();
        System.out.println("args = " + tmp.checkInclusionOffcial("abc", "bbbca"));
        System.out.println("args = " + tmp.checkInclusionOffcial("ab", "eidabooo"));
        System.out.println("args = " + tmp.checkInclusionOffcial("ab", "eidbbaooo"));
        System.out.println("args = " + tmp.checkInclusionOffcial("ab", "eidboaoo"));

    }

}

