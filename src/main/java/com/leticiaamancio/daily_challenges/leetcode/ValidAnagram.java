package com.leticiaamancio.daily_challenges.leetcode;

public class ValidAnagram {
    public static void main(String[] args) {
        var result = validAnagram("anagram", "nagaram");
        System.out.println("Result: " + result);
    }

    private static boolean validAnagram(String s, String t){
        if(s.length() != t.length()) return false;
        int[] freq = new int[26];

        for(char c : s.toCharArray()) freq[c - 'a']++;
        for(char c : t.toCharArray()) freq[c - 'a']--;

        for(int count : freq){
            if(count != 0) return false;
        }

        return true;
    }
}
