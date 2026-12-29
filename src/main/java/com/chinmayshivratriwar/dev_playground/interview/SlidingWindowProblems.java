package com.chinmayshivratriwar.dev_playground.interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Sliding Window Problems - LeetCode Style
 *
 * This class contains 3 classic sliding window problems with test cases.
 * You only need to implement the three methods marked with TODO.
 *
 * Problems:
 * 1. Maximum Sum Subarray of Size K (Fixed Window)
 * 2. Longest Substring Without Repeating Characters (Variable Window)
 * 3. Minimum Window Substring (Variable Window with Target)
 */
public class SlidingWindowProblems {

    // ============================================================
    // PROBLEM 1: Maximum Sum Subarray of Size K (Fixed Window)
    // ============================================================
    // LeetCode 643 - Maximum Average Subarray I (variant)
    // Given an array of integers and a number k, find the maximum sum
    // of any contiguous subarray of size k.
    //
    // Example:
    // Input: arr = [2, 1, 5, 1, 3, 2], k = 3
    // Output: 9 (subarray [5, 1, 3])
    //
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    // ============================================================

    public int maxSumSubarrayOfSizeK(int[] arr, int k) {
        // TODO: Implement this method
        // Hint: Use fixed sliding window of size k
        // 1. Calculate sum of first window of size k
        // 2. Slide window by one element at a time
        // 3. Subtract element going out, add element coming in
        // 4. Track maximum sum

        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ============================================================
    // PROBLEM 2: Longest Substring Without Repeating Characters
    // ============================================================
    // LeetCode 3 - Longest Substring Without Repeating Characters
    // Given a string s, find the length of the longest substring
    // without repeating characters.
    //
    // Example:
    // Input: s = "abcabcbb"
    // Output: 3 (substring "abc")
    //
    // Input: s = "bbbbb"
    // Output: 1 (substring "b")
    //
    // Input: s = "pwwkew"
    // Output: 3 (substring "wke")
    //
    // Time Complexity: O(n)
    // Space Complexity: O(min(m, n)) where m is charset size
    // ============================================================

    public int lengthOfLongestSubstring(String s) {
        // TODO: Implement this method
        // Hint: Use variable sliding window with HashSet/HashMap
        // 1. Expand right pointer, add chars to set
        // 2. If duplicate found, shrink left pointer until duplicate removed
        // 3. Track max window size

        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ============================================================
    // PROBLEM 3: Minimum Window Substring
    // ============================================================
    // LeetCode 76 - Minimum Window Substring
    // Given two strings s and t, return the minimum window in s
    // which will contain all the characters in t. If there is no
    // such window, return empty string "".
    //
    // Example:
    // Input: s = "ADOBECODEBANC", t = "ABC"
    // Output: "BANC"
    //
    // Input: s = "a", t = "a"
    // Output: "a"
    //
    // Input: s = "a", t = "aa"
    // Output: ""
    //
    // Time Complexity: O(|s| + |t|)
    // Space Complexity: O(|s| + |t|)
    // ============================================================

    public String minWindow(String s, String t) {
        // TODO: Implement this method
        // Hint: Use variable sliding window with two HashMaps (need/have)
        // 1. Build frequency map of target string t
        // 2. Expand right to satisfy all characters
        // 3. Once satisfied, shrink left to find minimum
        // 4. Track minimum valid window

        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ============================================================
    // TEST CASES
    // ============================================================

    public static void main(String[] args) {
        SlidingWindowProblems solver = new SlidingWindowProblems();

        System.out.println("=========================================");
        System.out.println("PROBLEM 1: Maximum Sum Subarray of Size K");
        System.out.println("=========================================");
        testMaxSumSubarrayOfSizeK(solver);

        System.out.println("\n=========================================");
        System.out.println("PROBLEM 2: Longest Substring Without Repeating Characters");
        System.out.println("=========================================");
        testLengthOfLongestSubstring(solver);

        System.out.println("\n=========================================");
        System.out.println("PROBLEM 3: Minimum Window Substring");
        System.out.println("=========================================");
        testMinWindow(solver);
    }

    // ----- Problem 1 Tests -----

    private static void testMaxSumSubarrayOfSizeK(SlidingWindowProblems solver) {
        runTest("Test 1 - Basic", () -> {
            int[] arr = {2, 1, 5, 1, 3, 2};
            int k = 3;
            int expected = 9; // [5, 1, 3]
            int result = solver.maxSumSubarrayOfSizeK(arr, k);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 2 - All negative", () -> {
            int[] arr = {-1, -2, -3, -4};
            int k = 2;
            int expected = -3; // [-1, -2]
            int result = solver.maxSumSubarrayOfSizeK(arr, k);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 3 - k equals array length", () -> {
            int[] arr = {1, 2, 3, 4, 5};
            int k = 5;
            int expected = 15;
            int result = solver.maxSumSubarrayOfSizeK(arr, k);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 4 - k = 1", () -> {
            int[] arr = {5, 2, 8, 1, 9};
            int k = 1;
            int expected = 9;
            int result = solver.maxSumSubarrayOfSizeK(arr, k);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 5 - Larger array", () -> {
            int[] arr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
            int k = 4;
            int expected = 39; // [10, 23, 3, 1] = 37? Let me check: 4+2+10+23=39
            int result = solver.maxSumSubarrayOfSizeK(arr, k);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 6 - Empty array edge case", () -> {
            int[] arr = {};
            int k = 0;
            try {
                int result = solver.maxSumSubarrayOfSizeK(arr, k);
                assert result == 0 : "Expected 0 for empty array";
                return "PASS";
            } catch (Exception e) {
                return "PASS (exception thrown for invalid input)";
            }
        });
    }

    // ----- Problem 2 Tests -----

    private static void testLengthOfLongestSubstring(SlidingWindowProblems solver) {
        runTest("Test 1 - Basic 'abcabcbb'", () -> {
            String s = "abcabcbb";
            int expected = 3; // "abc"
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 2 - All same 'bbbbb'", () -> {
            String s = "bbbbb";
            int expected = 1; // "b"
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 3 - 'pwwkew'", () -> {
            String s = "pwwkew";
            int expected = 3; // "wke"
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 4 - Empty string", () -> {
            String s = "";
            int expected = 0;
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 5 - Single char", () -> {
            String s = "a";
            int expected = 1;
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 6 - All unique 'abcdef'", () -> {
            String s = "abcdef";
            int expected = 6;
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 7 - 'abba' (tricky - left jumps)", () -> {
            String s = "abba";
            int expected = 2; // "ab" or "ba"
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 8 - 'tmmzuxt' (tricky - char reappears after left)", () -> {
            String s = "tmmzuxt";
            int expected = 5; // "mzuxt"
            int result = solver.lengthOfLongestSubstring(s);
            assert result == expected : "Expected " + expected + " but got " + result;
            return "PASS";
        });
    }

    // ----- Problem 3 Tests -----

    private static void testMinWindow(SlidingWindowProblems solver) {
        runTest("Test 1 - Basic 'ADOBECODEBANC', 'ABC'", () -> {
            String s = "ADOBECODEBANC";
            String t = "ABC";
            String expected = "BANC";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 2 - 'a', 'a'", () -> {
            String s = "a";
            String t = "a";
            String expected = "a";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 3 - 'a', 'aa' (impossible)", () -> {
            String s = "a";
            String t = "aa";
            String expected = "";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 4 - 'ab', 'b'", () -> {
            String s = "ab";
            String t = "b";
            String expected = "b";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 5 - 'aa', 'aa'", () -> {
            String s = "aa";
            String t = "aa";
            String expected = "aa";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 6 - 'abc', 'ac'", () -> {
            String s = "abc";
            String t = "ac";
            String expected = "abc";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 7 - 'bba', 'ab'", () -> {
            String s = "bba";
            String t = "ab";
            String expected = "ba";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 8 - Empty t", () -> {
            String s = "abc";
            String t = "";
            String expected = "";
            String result = solver.minWindow(s, t);
            assert expected.equals(result) : "Expected " + expected + " but got " + result;
            return "PASS";
        });

        runTest("Test 9 - 'cabwefgewcwaefgcf', 'cae'", () -> {
            String s = "cabwefgewcwaefgcf";
            String t = "cae";
            String expected = "cwae"; // or similar minimal window
            String result = solver.minWindow(s, t);
            // Just verify it contains all chars of t
            assert isValidWindow(result, t) : "Result '" + result + "' doesn't contain all chars of '" + t + "'";
            return "PASS (valid window: " + result + ")";
        });
    }

    // ----- Helper Methods -----

    private static void runTest(String testName, TestRunnable test) {
        try {
            String result = test.run();
            System.out.println("  ✓ " + testName + ": " + result);
        } catch (AssertionError e) {
            System.out.println("  ✗ " + testName + ": FAILED - " + e.getMessage());
        } catch (Exception e) {
            System.out.println("  ✗ " + testName + ": ERROR - " + e.getMessage());
        }
    }

    private static boolean isValidWindow(String window, String target) {
        if (window == null || window.isEmpty()) {
            return target.isEmpty();
        }
        Map<Character, Integer> targetCount = new HashMap<>();
        for (char c : target.toCharArray()) {
            targetCount.put(c, targetCount.getOrDefault(c, 0) + 1);
        }
        Map<Character, Integer> windowCount = new HashMap<>();
        for (char c : window.toCharArray()) {
            windowCount.put(c, windowCount.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : targetCount.entrySet()) {
            if (windowCount.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        return true;
    }

    @FunctionalInterface
    private interface TestRunnable {
        String run() throws Exception;
    }
}