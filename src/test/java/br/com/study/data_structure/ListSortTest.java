package br.com.study.data_structure;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ListSortTest {

    @Test
    void bubbleSort() {
        // Given
        var ints = new int[] {9,8,7,6,5,4,3,2,1,0};
        // When
        ListSort.bubbleSort(ints);
        // Then
        assertThat(ints)
                .containsExactly(0,1,2,3,4,5,6,7,8,9);
    }

    @Test
    void selectionSort() {
        // Given
        var ints = new int[] {9,8,7,6,5,4,3,2,1,0};
        // When
        ListSort.selectionSort(ints);
        // Then
        assertThat(ints)
                .containsExactly(0,1,2,3,4,5,6,7,8,9);
    }

    @Test
    void insertionSort() {
        // Given
        var ints = new int[] {9,8,7,6,5,4,3,2,1,0};
        // When
        ListSort.insertionSort(ints);
        // Then
        assertThat(ints)
                .containsExactly(0,1,2,3,4,5,6,7,8,9);
    }
}