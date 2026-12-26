package br.com.study.data_structure;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class Graph {

    private List<Node> nodes = new ArrayList<>();

    public void addNode(String name) {
        nodes.add(new Node(name));
    }

    public void addEdge(int from, int to) {
        var nodeFrom = nodes.get(from - 1);
        var nodeTo = nodes.get(to - 1);
        nodeFrom.addChild(nodeTo);
    }

    public boolean isThereRouteFromTo(int from, int to) {
        var nodeFrom = nodes.get(from - 1);
        var nodeTo = nodes.get(to - 1);
        return nodeFrom.isThereRouteTo(nodeTo);
    }

    @RequiredArgsConstructor
    public static class Node {

        @Getter
        private final String name;
        private final List<Node> children = new ArrayList<>();
        private boolean wasVisited;

        public void addChild(Node child) {
            children.add(child);
        }

        public boolean isThereRouteTo(Node to) {
            updateAllChildrenAsUnvisited();
            Queue<Node> queue = new ArrayDeque<>();
            Node current = this;
            while (current != null) {
                current.wasVisited = true;
                if (current == to)
                    return true;
                for (var child : current.children)
                    if (!child.wasVisited)
                        queue.add(child);
                current = queue.poll();
            }
            return false;
        }

        private void updateAllChildrenAsUnvisited() {
            Queue<Node> queue = new ArrayDeque<>();
            Node current = this;
            while (current != null) {
                current.wasVisited = false;
                for (var child : current.children)
                    if (child.wasVisited)
                        queue.add(child);
                current = queue.poll();
            }
        }

        @Override
        public String toString() {
            return "name: " + name + ", wasVisited: " + wasVisited;
        }
    }
}
