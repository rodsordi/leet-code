package br.com.study.cracking_interviews;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class C2_LinkedListTest {

    private C2_LinkedList c2LinkedList;

    @BeforeEach
    void beforeEach() {
        c2LinkedList = new C2_LinkedList();
    }

    @Test
    void removeDups() {
        // Given
        int[] ints = new int[]{2, 3, 3, 1, 2, 3};
        c2LinkedList.init(ints);
        // When
        c2LinkedList.removeDups();
        // Then
        assertThat(c2LinkedList.asList())
                .contains(1, 2, 3);
    }

    @ParameterizedTest
    @CsvSource({
            "1,3",
            "2,4",
            "3,2",
            "4,1",
            "5,5",
            "6,8",
            "7,6",
            "8,7",
    })
    public void getKth(int k, int expected) {
        // Given
        int[] ints = new int[]{7, 6, 8, 5, 1, 2, 4, 3};
        c2LinkedList.init(ints);
        // When
        var actual = c2LinkedList.p2_Return_Kth_to_Last(k);
        // Then
        assertThat(actual)
                .isEqualTo(expected);
    }

}