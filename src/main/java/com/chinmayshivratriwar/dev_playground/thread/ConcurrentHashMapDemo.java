package com.chinmayshivratriwar.dev_playground.thread;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentHashMapDemo {

    public static void main(String[] args) throws Exception {
        String input = "java thread java map thread java";
        String[] words = input.toLowerCase().split("\\W+");

        ConcurrentHashMap<String, Integer> wordCounts = new ConcurrentHashMap<>();
        int threadCount = 16;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        List<Future<?>> tasks = new ArrayList<>();

        for (int worker = 0; worker < threadCount; worker++) {
            int start = words.length * worker / threadCount;
            int end = words.length * (worker + 1) / threadCount;

            tasks.add(executor.submit(() -> {
                for (int i = start; i < end; i++) {
                    wordCounts.merge(words[i], 1, Integer::sum);
                }
            }));
        }

        executor.shutdown();
        for (Future<?> task : tasks) {
            task.get();
        }

        System.out.println("Word counts: " + new TreeMap<>(wordCounts));
    }
}
