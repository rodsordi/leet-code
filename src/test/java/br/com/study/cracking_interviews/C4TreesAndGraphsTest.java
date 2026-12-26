package br.com.study.cracking_interviews;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class C4TreesAndGraphsTest {

    private C4TreesAndGraphs c4TreesAndGraphs;

    @BeforeEach
    void beforeEach() {
        c4TreesAndGraphs = new C4TreesAndGraphs();
    }

    @Test
    void routeBetweenNodes() {
        // Given
        var names = new String[]{"1", "2", "3", "4", "5"};
        var edges = new String[]{"1-2", "2-3", "2-4", "1-3"};
        var graph = c4TreesAndGraphs.routeBetweenNodes(names, edges);

        // When - Then
        var actual = graph.isThereRouteFromTo(1, 2);
        assertThat(actual).isTrue();

        // And
        actual = graph.isThereRouteFromTo(1, 3);
        assertThat(actual).isTrue();

        // And
        actual = graph.isThereRouteFromTo(1, 4);
        assertThat(actual).isTrue();

        // And
        actual = graph.isThereRouteFromTo(2, 3);
        assertThat(actual).isTrue();

        // And
        actual = graph.isThereRouteFromTo(2, 4);
        assertThat(actual).isTrue();

        // And
        actual = graph.isThereRouteFromTo(3, 4);
        assertThat(actual).isFalse();

        // And
        actual = graph.isThereRouteFromTo(1, 5);
        assertThat(actual).isFalse();
    }

    @Test
    void minimalTree() {
        // Given
        int[] ints = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        // When
        var binarySearchTree = c4TreesAndGraphs.minimalTree(ints);
        // Then
        assertThat(binarySearchTree.getHeight()).isEqualTo(4);
        assertThat(binarySearchTree.getSize()).isEqualTo(15);
    }

    @Test
    void listOfDepths() {
        // Given
        int[] ints = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        // When
        var linkedLists = c4TreesAndGraphs.listOfDepths(ints);
        // Then
        assertThat(linkedLists).hasSize(4);
        // And
        var layer = linkedLists.getFirst();
        assertThat(layer).containsExactly(8);
        // And
        layer = linkedLists.get(1);
        assertThat(layer).containsExactly(4, 12);
        // And
        layer = linkedLists.get(2);
        assertThat(layer).containsExactly(2, 6, 10, 14);
        // And
        layer = linkedLists.get(3);
        assertThat(layer).containsExactly(1, 3, 5, 7, 9, 11, 13, 15);
    }
}