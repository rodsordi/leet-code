package br.com.study.data_structure;

import lombok.RequiredArgsConstructor;

public class Queue {

    private Node first;
    private Node last;

    public void add(int data) {
        Node node = new Node(data);
        if (last != null)
            last.next = node;
        last = node;
        if (first == null)
            first = node;
    }

    public int remove() {
        if (first == null)
            throw new NoSuchElementException();
        int result = first.data;
        first = first.next;
        if (first == null)
            last = null;
        return result;
    }

    public int peek() {
        if (first == null)
            throw new NoSuchElementException();
        return first.data;
    }

    public boolean isEmpty() {
        return first == null;
    }

    @RequiredArgsConstructor
    private static class Node {

        private final int data;
        private Node next;
    }

    public static class NoSuchElementException extends RuntimeException {

    }
}
