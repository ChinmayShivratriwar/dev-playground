package com.chinmayshivratriwar.dev_playground.interview;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    private static LRUNode head = new LRUNode();
    private static LRUNode tail = new LRUNode();

    // FIX 1:
    // Capacity is the MAXIMUM capacity and should never change.
    private static final int CAPACITY = 4;

    private static int CURR_CAPACITY = 0;

    private static Map<Integer, LRUNode> cacheMap = new HashMap<>();


    public static void put(int key, int value) {

        if (cacheMap.containsKey(key)) {

            // FIX 2:
            // Don't call get() and then delete() again.
            // get() itself will move the node to the head.

            LRUNode retrievedNode = cacheMap.get(key);

            retrievedNode.value = value;

            // Updating an existing key makes it recently used.
            moveToHead(retrievedNode);

        } else {
            handleNewInsertions(key, value);
        }
    }


    private static void handleNewInsertions(int key, int value) {

        if (CURR_CAPACITY < CAPACITY) {

            insertNewNode(key, value);

        } else {

            // Cache is full.
            deleteLeastRecentlyUsedNode();

            insertNewNode(key, value);
        }
    }


    private static void insertNewNode(int key, int value) {

        LRUNode newNode = new LRUNode(key, value);

        // Add to HashMap
        cacheMap.put(key, newNode);

        // Add to front of linked list
        addToHead(newNode);

        CURR_CAPACITY++;
    }


    private static void deleteLeastRecentlyUsedNode() {

        // LRU node is immediately before tail
        LRUNode leastUsedNode = tail.prev;

        // FIX 3:
        // Remove from HashMap as well.
        cacheMap.remove(leastUsedNode.key);

        // Remove from linked list
        delete(leastUsedNode);

        CURR_CAPACITY--;
    }


    public static Integer get(int key) {

        if (cacheMap.containsKey(key)) {

            LRUNode eligibleNode = cacheMap.get(key);

            // FIX 4:
            // Accessing an element makes it MOST recently used.
            moveToHead(eligibleNode);

            return eligibleNode.value;

        } else {
            return null;
        }
    }


    // FIX 5:
    // Move an existing node to the head.
    private static void moveToHead(LRUNode node) {

        // Remove node from current position
        delete(node);

        // Add it to front
        addToHead(node);
    }


    private static void intializeHeadTail(LRUNode head, LRUNode tail) {

        head.next = tail;
        tail.prev = head;
    }


    private static void addToHead(LRUNode currNode) {

        if (head.next == tail) {

            head.next = currNode;

            currNode.prev = head;
            currNode.next = tail;

            tail.prev = currNode;

        } else {

            LRUNode nextToHead = head.next;

            head.next = currNode;

            currNode.prev = head;
            currNode.next = nextToHead;

            nextToHead.prev = currNode;
        }
    }


    private static void delete(LRUNode eligibleNode) {

        LRUNode prevNode = eligibleNode.prev;
        LRUNode nextNode = eligibleNode.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;

        eligibleNode.next = null;
        eligibleNode.prev = null;
    }


    // FIX 6:
    // Since you're using static fields for this implementation,
    // reset the cache before every independent test.
    private static void resetCache() {

        head = new LRUNode();
        tail = new LRUNode();

        CURR_CAPACITY = 0;

        cacheMap.clear();

        intializeHeadTail(head, tail);
    }


    public static void main(String[] args) {

        resetCache();

        // =========================
        // TEST 1: Basic put + get
        // =========================

        put(1, 100);

        System.out.println(get(1));
        // Expected: 100


        // =========================
        // TEST 2: Multiple entries
        // =========================

        resetCache();

        put(1, 100);
        put(2, 200);
        put(3, 300);
        put(4, 400);

        System.out.println(get(1));
        // Expected: 100

        System.out.println(get(2));
        // Expected: 200

        System.out.println(get(3));
        // Expected: 300

        System.out.println(get(4));
        // Expected: 400


        // =========================
        // TEST 3: Get non-existing key
        // =========================

        System.out.println(get(99));
        // Expected: null


        // =========================
        // TEST 4: Update existing key
        // =========================

        put(2, 999);

        System.out.println(get(2));
        // Expected: 999


        // =========================
        // TEST 5: Capacity exceeded
        // =========================

        resetCache();

        put(1, 100);
        put(2, 200);
        put(3, 300);
        put(4, 400);

        put(5, 500);

        System.out.println(get(5));
        // Expected: 500


        // =========================
        // TEST 6: LRU behavior
        // =========================

        resetCache();

        put(1, 100);
        put(2, 200);
        put(3, 300);
        put(4, 400);

        /*
           Current order:

           4 -> 3 -> 2 -> 1
           MRU           LRU
        */

        get(1);

        /*
           Current order:

           1 -> 4 -> 3 -> 2
           MRU           LRU
        */

        put(5, 500);

        /*
           Key 2 should be evicted.
        */

        System.out.println(get(5));
        // Expected: 500

        System.out.println(get(1));
        // Expected: 100

        System.out.println(get(2));
        // Expected: null


        // =========================
        // TEST 7: Repeated get
        // =========================

        resetCache();

        put(1, 100);
        put(2, 200);
        put(3, 300);
        put(4, 400);

        get(1);
        get(1);
        get(1);

        put(5, 500);

        System.out.println(get(1));
        // Expected: 100

        System.out.println(get(2));
        // Expected: null


        // =========================
        // TEST 8: Updating existing key
        // =========================

        resetCache();

        put(1, 100);
        put(2, 200);
        put(3, 300);
        put(4, 400);

        put(1, 111);

        put(5, 500);

        System.out.println(get(1));
        // Expected: 111

        System.out.println(get(2));
        // Expected: null


        // =========================
        // TEST 9: Same key repeatedly
        // =========================

        resetCache();

        put(1, 100);
        put(1, 200);
        put(1, 300);

        System.out.println(get(1));
        // Expected: 300


        // =========================
        // TEST 10: Negative keys
        // =========================

        resetCache();

        put(-1, 100);

        System.out.println(get(-1));
        // Expected: 100


        // =========================
        // TEST 11: Zero as key
        // =========================

        put(0, 999);

        System.out.println(get(0));
        // Expected: 999


        // =========================
        // TEST 12: Negative values
        // =========================

        put(10, -500);

        System.out.println(get(10));
        // Expected: -500
    }
}