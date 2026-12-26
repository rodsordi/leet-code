package br.com.study.cracking_interviews;

import br.com.study.data_structure.BinarySearchTree;
import br.com.study.data_structure.Graph;

import java.util.LinkedList;
import java.util.List;

public class C4TreesAndGraphs {

    /**
     * Route Between Nodes: Given a directed graph, design an algorithm to find out whether there is a route between two nodes.
     * problem: 121
     * solution: 253
     */
    public Graph routeBetweenNodes(String[] names, String[] edges) {
        var graph = new Graph();

        for (var name : names)
            graph.addNode(name);

        for (var edge : edges) {
            var split = edge.split("-");
            int from = Integer.parseInt(split[0]);
            int to = Integer.parseInt(split[1]);
            graph.addEdge(from, to);
        }

        return graph;
    }

    /**
     *  Minimal Tree: Given a sorted (increasing order) array with unique integer elements, write an algorithm to create a binary search tree with minimal height.
     * problem: 121
     * solution: 254
     */
    public BinarySearchTree minimalTree(int[] ints) {
        var binarySearchTree = new BinarySearchTree();
        binarySearchTree.buildMinimalTree(ints);
        return binarySearchTree;
    }

    /**
     * Given a binary tree, design an algorithm which creates a linked list of all the nodes at each depth (e.g., if you have a tree with depth D, you'll have D linked lists).
     * problem: 121
     * solution:
     */
    public List<LinkedList<Integer>> listOfDepths(int[] ints) {
        var binarySearchTree = new BinarySearchTree();
        binarySearchTree.buildMinimalTree(ints);
        return binarySearchTree.getLinkedListByDepth();
    }
}
