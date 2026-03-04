package com.leticiaamancio.daily_challenges.leetcode;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseWordsString {
    public static void main(String[] args) {
        var wordReversed = reverse("  hello world  ");
        System.out.println("Word: " + wordReversed);
    }

    private static String reverse(String s) {
        String[] words = s.trim().split("\\s+");
        List<String> listWords = Arrays.asList(words);
        Collections.reverse(listWords);

        return String.join(" ", listWords);
    }

    private static String reverseOtherOption(String s){
        String[] words = s.split(" ");

        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(" ");
        }

        return sb.toString();
    }
}
