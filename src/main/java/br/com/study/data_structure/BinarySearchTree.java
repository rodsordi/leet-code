package br.com.study.data_structure;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BinarySearchTree {

    private Node root;

    public void build123() {
        int[] ints = new int[]{2, 1, 3};
        for (var data : ints)
            insert(data);
    }

    public void build(int... ints) {
        for (var data : ints)
            insert(data);
    }

    public void buildMinimalTree(int[] ints) {
        buildMinimalTree(ints, 0, ints.length - 1);
    }

    private void buildMinimalTree(int[] ints, int start, int end) {
        if (start > end)
            return;
        int size = end - start;
        int middle = start + (size / 2);
        insert(ints[middle]);
        buildMinimalTree(ints, start, middle - 1);
        buildMinimalTree(ints, middle + 1, end);
    }

    public void insert(int data) {
        if (root == null)
            root = new Node(data);
        else
            insert(root, data);
    }

    private void insert(Node node, int data) {
        if (data <= node.data) {
            if (node.left != null)
                insert(node.left, data);
            else
                node.left = new Node(data);
        } else {
            if (node.right != null)
                insert(node.right, data);
            else
                node.right = new Node(data);
        }
    }

    public int getSize() {
        return getSize(root);
    }

    private int getSize(Node node) {
        if (node == null)
            return 0;
        else
            return getSize(node.left) + 1 + getSize(node.right);
    }

    public int getMaxDepth() {
        return getMaxDepth(root);
    }

    private int getMaxDepth(Node node) {
        if (node == null)
            return 0;
        else {
            var maxDepthLeft = getMaxDepth(node.left);
            var maxDepthRight = getMaxDepth(node.right);
            return Math.max(maxDepthLeft, maxDepthRight) + 1;
        }
    }

    public int getMinValue() {
        return getMinValue(root);
    }

    private int getMinValue(Node node) {
        while (node.left != null)
            node = node.left;
        return node.data;
    }

    public String printTree() {
        return printTree(root, "").trim();
    }

    private String printTree(Node node, String print) {
        if (node == null)
            return print;
        else
            return printTree(node.left, print) +
                    " " + node.data +
                    printTree(node.right, print);
    }

    public String printPostorder() {
        return printPostorder(root, "").trim();
    }

    private String printPostorder(Node node, String print) {
        if (node == null)
            return print;
        else
            return printPostorder(node.left, print) +
                    printPostorder(node.right, print) +
                    " " + node.data;
    }

    public boolean hasPathSum(int expectedPathSum) {
        return hasPathSum(root, expectedPathSum);
    }

    private boolean hasPathSum(Node node, int currentSum) {
        if (node == null)
            return currentSum == 0;
        else {
            var nextSum = currentSum - node.data;
            return hasPathSum(node.left, nextSum) || hasPathSum(node.right, nextSum);
        }
    }

    public List<String> printPaths() {
        return printPaths(root, new ArrayList<>(), "");
    }

    private List<String> printPaths(Node node, List<String> paths, String path) {
        if (node != null) {
            path += node.data + " ";
            if (node.left == null && node.right == null)
                paths.add(path.trim());
            else {
                printPaths(node.left, paths, path);
                printPaths(node.right, paths, path);
            }
        }
        return paths;
    }

    public void mirror() {
        mirror(root);
    }

    private void mirror(Node node) {
        if (node == null)
            return;

        mirror(node.left);
        mirror(node.right);

        var aux = node.left;
        node.left = node.right;
        node.right = aux;
    }

    public void doubleTree() {
        doubleTree(root);
    }

    private void doubleTree(Node node) {
        if (node == null)
            return;

        doubleTree(node.left);
        doubleTree(node.right);

        var aux = node.left;
        node.left = new Node(node.data);
        node.left.left = aux;
    }

    public boolean sameTree(BinarySearchTree other) {
        return sameTree(root, other.root);
    }

    private boolean sameTree(Node node, Node other) {
        if (node == null || other == null)
            return node == other;

        if (node.data != other.data)
            return false;

        return sameTree(node.left, other.left) &&
                sameTree(node.right, other.right);
    }

    public int getHeight() {
        var layer = new ArrayList<Node>();
        layer.add(root);
        return getHeight(layer, 0);
    }

    private int getHeight(List<Node> layer, int height) {
        if (layer.isEmpty())
            return height;
        var nextLayer = new ArrayList<Node>();
        for (var node : layer) {
            if (node.left != null)
                nextLayer.add(node.left);
            if (node.right != null)
                nextLayer.add(node.right);
        }
        return getHeight(nextLayer, height + 1);
    }

    public List<LinkedList<Integer>> getLinkedListByDepth() {
        var layer = new LinkedList<Node>();
        layer.add(root);
        return getLinkedListByDepth(new ArrayList<>(), layer);
    }

    private List<LinkedList<Integer>> getLinkedListByDepth(List<LinkedList<Integer>> linkedLists, LinkedList<Node> layer) {
        if (layer.isEmpty())
            return linkedLists;
        var currentIntLayer = new LinkedList<Integer>();
        var nextLayer = new LinkedList<Node>();
        Node current = layer.poll();
        while (current != null) {
            currentIntLayer.add(current.data);
            if (current.left != null)
                nextLayer.add(current.left);
            if (current.right != null)
                nextLayer.add(current.right);
            current = layer.poll();
        }
        linkedLists.add(currentIntLayer);
        return getLinkedListByDepth(linkedLists, nextLayer);
    }

    public static class Node {
        public final int data;
        public Node left;
        public Node right;

        private Node(int data) {
            this.data = data;
        }

        @Override
        public String toString() {
            return "data: " + data +
                    ", left: " + (left != null ? left.data : "null") +
                    ", right: " + (right != null ? right.data : "null");
        }
    }
}
