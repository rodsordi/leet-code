package br.com.study.data_structure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BinaryTreeTest {

    private BinaryTree binaryTree;

    private final int[] example = new int[]{5, 3, 8, 9, 1, 2, 4, 6, 7};

    @BeforeEach
    void beforeEach() {
        binaryTree = new BinaryTree();
    }

    @Test
    void build123() {
        // Given
        binaryTree.build123();
        // Then
        assertThat(binaryTree.printTree())
                .isEqualTo("1 2 3");
    }

    @Test
    void size() {
        // Given
        binaryTree.build(example);
        // When
        var actual = binaryTree.getSize();
        // Then
        assertThat(actual)
                .isEqualTo(9);
    }

    @Test
    void depth() {
        // Given
        binaryTree.build(example);
        // When
        var actual = binaryTree.getMaxDepth();
        // Then
        assertThat(actual)
                .isEqualTo(4);
    }

    @Test
    void minValue() {
        // Given
        binaryTree.build(example);
        // When
        var actual = binaryTree.getMinValue();
        // Then
        assertThat(actual)
                .isEqualTo(1);
    }

    @Test
    void printTree() {
        // Given
        binaryTree.build(example);
        // Then
        assertThat(binaryTree.printTree())
                .isEqualTo("1 2 3 4 5 6 7 8 9");
    }

    @Test
    void printPostorder() {
        // Given
        binaryTree.build(example);
        // Then
        assertThat(binaryTree.printPostorder())
                .isEqualTo("2 1 4 3 7 6 9 8 5");
    }

    @Test
    void hasPathSum1() {
        // Given
        binaryTree.build(1, 2, 3, 4, 5);
        // Then
        assertThat(binaryTree.hasPathSum(15))
                .isTrue();
    }

    @Test
    void hasPathSum2() {
        // Given
        binaryTree.build(2, 3, 1);
        // Then
        assertThat(binaryTree.hasPathSum(3))
                .isTrue();
    }

    @Test
    void printPaths() {
        // Given
        binaryTree.build(example);
        // Then
        assertThat(binaryTree.printPaths())
                .contains("5 3 1 2")
                .contains("5 3 4")
                .contains("5 8 9")
                .contains("5 8 6 7");
    }

    @Test
    void mirror() {
        // Given
        binaryTree.build(example);
        // When
        binaryTree.mirror();
        // Then
        assertThat(binaryTree.printTree())
                .isEqualTo("9 8 7 6 5 4 3 2 1");
    }

    @Test
    void doubleTree() {
        // Given
        binaryTree.build123();
        // When
        binaryTree.doubleTree();
        // Then
        assertThat(binaryTree.printTree())
                .isEqualTo("1 1 2 2 3 3");
    }

    @Test
    void sameTree1() {
        // Given
        binaryTree.build123();
        // And
        var other = new BinaryTree();
        other.build123();
        // Then
        assertThat(binaryTree.sameTree(other))
                .isTrue();
    }

    @Test
    void sameTree2() {
        // Given
        binaryTree.build123();
        // And
        var other = new BinaryTree();
        other.build(example);
        // Then
        assertThat(binaryTree.sameTree(other))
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