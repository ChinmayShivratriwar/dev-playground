package com.chinmayshivratriwar.dev_playground.interview;

public class LRUNode {
    public int key;
    public int value;
    public LRUNode prev;
    public LRUNode next;

    public LRUNode(int key, int value) {
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }

    public LRUNode(int key, int value, LRUNode prev, LRUNode next) {
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }

    public LRUNode() {
        this.prev = null;
        this.next = null;
        this.key = -1;
        this.value = -1;
    }
}
