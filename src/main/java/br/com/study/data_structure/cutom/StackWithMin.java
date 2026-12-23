package br.com.study.data_structure.cutom;

import lombok.RequiredArgsConstructor;

public class StackWithMin {

    private Node top;

    private Node min;

    public int pop() {
        if (top == null)
            throw new EmptyStackException();
        int result = top.data;
        top = top.next;
        popMin(result);
        return result;
    }

    private void popMin(int current) {
        if (min.data == current)
            min = min.next;
    }

    public void push(int data) {
        Node node = new Node(data);
        node.next = top;
        top = node;
        pushMin(data);
    }

    private void pushMin(int data) {
        if (min == null)
            min = new Node(data);
        else if (min.data > data) {
            Node minNode = new Node(data);
            minNode.next = min;
            min = minNode;
        }
    }

    public int peek() {
        if (top == null)
            throw new EmptyStackException();
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int getMin() {
        if (min == null)
            throw new EmptyStackException();
        return min.data;
    }

    @RequiredArgsConstructor
    private static class Node {

        private final int data;
        private Node next;
    }

    public static class EmptyStackException extends RuntimeException {
    }
}
