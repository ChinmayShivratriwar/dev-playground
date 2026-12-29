package com.chinmayshivratriwar.dev_playground.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Interview {
    public static void main(String[] args) {
        String name = "Chinmay";
        Map<Character, Long> charCounts = name.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(charCounts);

        String reversed = name.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .reduce("", (a, b) -> b + a);

        System.out.println(reversed); // yamnihC

        String sorted = name.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .sorted()
                .reduce("", (a,b) -> a + b);

        System.out.println(sorted);

        Set<String> vowels = Set.of("a","e","i","o","u");
        String sortedVowels = name.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .filter(c -> !vowels.contains(c.toLowerCase()))
                .sorted(Comparator.reverseOrder())
                .reduce("", (a,b) -> a + b);

        System.out.println(sortedVowels);

        List<String> charCountsDuplicate = name.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(entry -> String.valueOf(entry.getKey()))
                .toList();

        System.out.println(charCountsDuplicate);
    }
}
