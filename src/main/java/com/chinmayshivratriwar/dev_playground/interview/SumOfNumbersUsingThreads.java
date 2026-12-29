package com.chinmayshivratriwar.dev_playground.interview;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SumOfNumbersUsingThreads {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        int start = 1;
        int end = 100;
        int numThreads = 4;

        int range = (end - start + 1) / numThreads;

        System.out.println(calculateSumExecutorService(start, end, numThreads, range));
        System.out.println(calculateSumUsingThreads(start, end, numThreads, range));
    }

    private static int calculateSumExecutorService(int start, int end, int numThreads, int range) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(numThreads);
        List<Future<Integer>> futures = new ArrayList<>();

        for(int i = 0; i < numThreads; i++) {
            int threadStart = start + i * range;
            int threadEnd = (i == numThreads - 1) ? end : threadStart + range - 1;

            futures.add(
                    executorService.submit(() -> {
                        int sum = 0;
                        for (int j = threadStart; j <= threadEnd; j++) {
                            sum += j;
                        }
                        return sum;
                    })
            );
        }
        int totalSum = 0;
        for (Future<Integer> future : futures) {
            totalSum += future.get();
        }

        executorService.shutdown();
        System.out.println("Sum from " + start + " to " + end + " = " + totalSum);


        return totalSum;
    }

    private static int calculateSumUsingThreads(int start, int end, int numThreads, int range) throws InterruptedException {
        Thread[] threads = new Thread[numThreads];
        int[] sums = new int[numThreads];

        for (int i = 0; i < numThreads; i++) {
            int threadIndex = i;
            int threadStart = start + i * range;
            int threadEnd = (i == numThreads - 1) ? end : threadStart + range - 1;

            threads[i] = new Thread(() -> {
                int sum = 0;
                for (int j = threadStart; j <= threadEnd; j++) {
                    sum += j;
                }
                sums[threadIndex] = sum;
            });

            threads[i].start();

        }

        int totalSum = 0;
        for (int i = 0; i < numThreads; i++) {
            threads[i].join();
        }

        for(int sum : sums) {
            totalSum += sum;
        }

        System.out.println("Sum from " + start + " to " + end + " = " + totalSum);
        return totalSum;
    }
}
