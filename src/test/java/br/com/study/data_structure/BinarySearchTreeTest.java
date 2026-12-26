package br.com.study.data_structure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BinarySearchTreeTest {

    private BinarySearchTree binarySearchTree;

    private final int[] example = new int[]{5, 3, 8, 9, 1, 2, 4, 6, 7};

    @BeforeEach
    void beforeEach() {
        binarySearchTree = new BinarySearchTree();
    }

    @Test
    void build123() {
        // Given
        binarySearchTree.build123();
        // Then
        assertThat(binarySearchTree.printTree())
                .isEqualTo("1 2 3");
    }

    @Test
    void size() {
        // Given
        binarySearchTree.build(example);
        // When
        var actual = binarySearchTree.getSize();
        // Then
        assertThat(actual)
                .isEqualTo(9);
    }

    @Test
    void depth() {
        // Given
        binarySearchTree.build(example);
        // When
        var actual = binarySearchTree.getMaxDepth();
        // Then
        assertThat(actual)
                .isEqualTo(4);
    }

    @Test
    void minValue() {
        // Given
        binarySearchTree.build(example);
        // When
        var actual = binarySearchTree.getMinValue();
        // Then
        assertThat(actual)
                .isEqualTo(1);
    }

    @Test
    void printTree() {
        // Given
        binarySearchTree.build(example);
        // Then
        assertThat(binarySearchTree.printTree())
                .isEqualTo("1 2 3 4 5 6 7 8 9");
    }

    @Test
    void printPostorder() {
        // Given
        binarySearchTree.build(example);
        // Then
        assertThat(binarySearchTree.printPostorder())
                .isEqualTo("2 1 4 3 7 6 9 8 5");
    }

    @Test
    void hasPathSum1() {
        // Given
        binarySearchTree.build(1, 2, 3, 4, 5);
        // Then
        assertThat(binarySearchTree.hasPathSum(15))
                .isTrue();
    }

    @Test
    void hasPathSum2() {
        // Given
        binarySearchTree.build(2, 3, 1);
        // Then
        assertThat(binarySearchTree.hasPathSum(3))
                .isTrue();
    }

    @Test
    void printPaths() {
        // Given
        binarySearchTree.build(example);
        // Then
        assertThat(binarySearchTree.printPaths())
                .contains("5 3 1 2")
                .contains("5 3 4")
                .contains("5 8 9")
                .contains("5 8 6 7");
    }

    @Test
    void mirror() {
        // Given
        binarySearchTree.build(example);
        // When
        binarySearchTree.mirror();
        // Then
        assertThat(binarySearchTree.printTree())
                .isEqualTo("9 8 7 6 5 4 3 2 1");
    }

    @Test
    void doubleTree() {
        // Given
        binarySearchTree.build123();
        // When
        binarySearchTree.doubleTree();
        // Then
        assertThat(binarySearchTree.printTree())
                .isEqualTo("1 1 2 2 3 3");
    }

    @Test
    void sameTree1() {
        // Given
        binarySearchTree.build123();
        // And
        var other = new BinarySearchTree();
        other.build123();
        // Then
        assertThat(binarySearchTree.sameTree(other))
                .isTrue();
    }

    @Test
    void sameTree2() {
        // Given
        binarySearchTree.build123();
        // And
        var other = new BinarySearchTree();
        other.build(example);
        // Then
        assertThat(binarySearchTree.sameTree(other))
                .isFalse();
    }

//    @Test
//    void isBST1() {
//        // Given
//        binaryTree.build(example);
//        // When
//        var actual = binaryTree.isBST();
//        // Then
//        assertThat(actual)
//                .isTrue();
//    }
}