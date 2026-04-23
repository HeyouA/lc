package org.example.quick.d260418;

import java.util.ArrayList;
import java.util.List;

/*
* https://leetcode.cn/problems/find-all-anagrams-in-a-string/description/
*
* 给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。



示例 1:

输入: s = "cbaebabacd", p = "abc"
输出: [0,6]
解释:
起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
 示例 2:

输入: s = "abab", p = "ab"
输出: [0,1,2]
解释:
起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。


提示:

1 <= s.length, p.length <= 3 * 104
s 和 p 仅包含小写字母
* */
public class Lc1_438 {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        if (p.length() > s.length()) return res;
        //记录p字串的字母和频次
        int[] pCnt = new int[26];
        for (char c : p.toCharArray()) {
            pCnt[c - 'a']++;
        }
        //滑动窗口
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            pCnt[s.charAt(right) - 'a']--;
            while (pCnt[s.charAt(right) - 'a'] < 0) {
                pCnt[s.charAt(left++) - 'a']++;
            }
            if (right - left + 1 == p.length()) {
                res.add(left);
//                pCnt[s.charAt(left++) - 'a']++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        Lc1_438 tmp = new Lc1_438();
        System.out.println("args = " + tmp.findAnagrams("cbaebabacd", "abc"));//输出: [0,6]
        System.out.println("args = " + tmp.findAnagrams("abab", "ab"));//输出: [0,1,2]

    }

}

