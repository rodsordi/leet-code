package br.com.study.data_structure;

import lombok.RequiredArgsConstructor;

public class Stack {

    private Node top;

    public int pop() {
        if (top == null)
            throw new EmptyStackException();
        int result = top.data;
        top = top.next;
        return result;
    }

    public void push(int data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
    }

    public int peek() {
        if (top == null)
            throw new EmptyStackException();
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    @RequiredArgsConstructor
    private static class Node {

        private final int data;
        private Node next;
    }

    public static class EmptyStackException extends RuntimeException {
    }
}
