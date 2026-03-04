package com.leticiaamancio.daily_challenges.leetcode;

public class MinimumStepsMakeTwoStringsAnagram {
    public static void main(String[] args) {
       var qtdSteps = minSteps("bab", "aba");

        System.out.printf("Quantity of steps: " + qtdSteps);
    }

    private static int minSteps(String s, String t){
        int[] freq = new int[26];

        for(char c : s.toCharArray()) freq[c - 'a']++;
        for(char c : t.toCharArray()) freq[c - 'a']--;

        int steps = 0;
        for(int count : freq){
            if(count > 0) steps += count;
        }

        return steps;
    }
}
