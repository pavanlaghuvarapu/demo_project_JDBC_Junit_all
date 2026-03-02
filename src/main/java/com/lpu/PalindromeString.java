package com.lpu;

import java.util.*;
public class PalindromeString {

    public static boolean isPalindrome(String str) {
        if (str == null) return false;

        str = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}


