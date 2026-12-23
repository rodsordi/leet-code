package br.com.study.data_structure;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

public class LinkedList {

    private Node head;

    public List<Integer> asList() {
        List<Integer> result = new ArrayList<>();
        Node current = head;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }

    public void appendToHead(int data) {
        Node newHead = new Node(data);
        newHead.next = head;
        head = newHead;
    }

    public void appendToTail(int data) {
        Node end = new Node(data);
        Node current = head;
        while (current.next != null)
            current = current.next;
        current.next = end;
    }

    public void deleteNode(int data) {
        if (head.data == data)
            head = head.next;

        Node current = head;
        while (current.next != null) {
            if (current.next.data == data)
                current.next = current.next.next;
            current = current.next;
        }
    }

    public void removeDups() {
        Node current = head;
        while (current.next != null) {
            removeDups(current);
            current = current.next;
        }
    }

    private void removeDups(Node node) {
        Node current = node;
        while (current != null && current.next != null) {
            if (current.next.data == node.data)
                current.next = current.next.next;
            current = current.next;
        }
    }

    public int getKthToLast(int k) {
        int[] result = new int[1];
        getKthToLast(head, k, result);
        return result[0];
    }

    private int getKthToLast(Node node, int k, int[] result) {
        if (node == null)
            return 0;
        int index = getKthToLast(node.next, k, result) + 1;
        if (index == k)
            result[0] = node.data;
        return index;
    }

    @RequiredArgsConstructor
    private static class Node {

        private final int data;
        private Node next;

        @Override
        public String toString() {
            return "data: " + data + ", next: " + (next != null ? next.data : null);
        }
    }
}
