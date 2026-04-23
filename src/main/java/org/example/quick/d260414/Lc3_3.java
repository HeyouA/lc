package org.example.quick.d260414;

import java.util.HashMap;
import java.util.Map;

/*
* https://leetcode.cn/problems/longest-substring-without-repeating-characters/
*
* 给定一个字符串 s ，请你找出其中不含有重复字符的 最长 子串 的长度。

示例 1:

输入: s = "abcabcbb"
输出: 3
解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。注意 "bca" 和 "cab" 也是正确答案。
示例 2:

输入: s = "bbbbb"
输出: 1
解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
示例 3:

输入: s = "pwwkew"
输出: 3
解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
     请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。

提示：

0 <= s.length <= 5 * 104
s 由英文字母、数字、符号和空格组成
* */
public class Lc3_3 {

    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int res = 0;
        for (int left = 0, right = 0; right < s.length(); right++) {
            if (map.containsKey(s.charAt(right))) {
                left = Math.max(left, map.get(s.charAt(right)) + 1);
            }
            map.put(s.charAt(right), right);
            res = Math.max(res, right - left + 1);
        }
        return res;
    }

    public int lengthOfLongestSubstringCommon(String s) {
        Map<Character, Integer> sw = new HashMap<>();
        int res = 0;
        for (int left = 0, right = 0; right < s.length(); right++) {
            //缩小窗口
            while (sw.containsKey(s.charAt(right)) && left <= sw.get(s.charAt(right))) {
                sw.remove(s.charAt(left++));
            }
            res = Math.max(res, right - left + 1);
            sw.put(s.charAt(right), right);
        }
        return res;
    }

    public int lengthOfLongestSubstringOld(String s) {
        Map<Character, Integer> sw = new HashMap<>();
        int left = 0, right = 0, max = 0;
        while (right < s.length()) {
            Integer index = sw.get(s.charAt(right));
            if (index != null) {
                //缩小窗口
                while (left <= index) {
                    sw.remove(s.charAt(left++));
                }
            }
            max = Math.max(max, right - left + 1);
            sw.put(s.charAt(right), right);
            right++;
        }
        return max;
    }




    public static void main(String[] args) {
        Lc3_3 tmp = new Lc3_3();
//        int[] tmpArr = {1, 1};//1
        System.out.println("args = " + tmp.lengthOfLongestSubstring("abcabcbb"));//3
        //abc cbe
        System.out.println("args = " + tmp.lengthOfLongestSubstring("bbbbb"));//1
        System.out.println("args = " + tmp.lengthOfLongestSubstring("pwwkew"));//3
        System.out.println("args = " + tmp.lengthOfLongestSubstring(" "));//1
        System.out.println("args = " + tmp.lengthOfLongestSubstring("au"));//2

    }

}

