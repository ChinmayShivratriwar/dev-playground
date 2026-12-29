package com.chinmayshivratriwar.dev_playground.interview;

public class DeadlockDemo {

    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {

        Thread thread1 = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Thread 1: Holding lockA...");
                sleep(100);
                System.out.println("Thread 1: Waiting for lockB...");
                synchronized (lockB) {
                    System.out.println("Thread 1: Acquired lockB!");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Thread 2: Holding lockB...");
                sleep(100);
                System.out.println("Thread 2: Waiting for lockA...");
                synchronized (lockA) {
                    System.out.println("Thread 2: Acquired lockA!");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}