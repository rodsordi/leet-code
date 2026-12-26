package br.com.study.cracking_interviews;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class C5BitManipulationTest {

    private C5BitManipulation c5BitManipulation;

    @BeforeEach
    void beforeEach() {
        c5BitManipulation = new C5BitManipulation();
    }

    @ParameterizedTest
    @CsvSource({
            "8, 0",
            "7, 1",
            "6, 0",
            "5, 1",
            "4, 0",
            "3, 0",
            "2, 0",
            "1, 0",
    })
    void getBit(int i, int expected) {
        // Given
        byte num = 0b01010000;
        // When
        var actual = c5BitManipulation.getBit(num, i);
        // Then
        assertThat(actual).isEqualTo(expected == 1);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 00000001",
            "2, 00000010",
            "3, 00000100",
            "4, 00001000",
            "5, 00010000",
            "6, 00100000",
            "7, 01000000",
            "8, 10000000",
    })
    void setBit(int i, String expectedStr) {
        // Given
        var num = 0;
        // When
        var actual = c5BitManipulation.setBit(num, i);
        // Then
        var expected = Integer.parseInt(expectedStr, 2);
        assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 11111110",
            "2, 11111101",
            "3, 11111011",
            "4, 11110111",
            "5, 11101111",
            "6, 11011111",
            "7, 10111111",
            "8, 01111111",
    })
    void clearBit(int i, String expectedStr) {
        // Given
        var num = 0b11111111;
        // When
        var actual = c5BitManipulation.clearBit(num, i);
        // Then
        var expected = Integer.parseInt(expectedStr, 2);
        assertThat(actual).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "00000000, 1, 1, 00000001",
            "00000000, 2, 1, 00000010",
            "00000000, 3, 1, 00000100",
            "00000000, 4, 1, 00001000",
            "00000000, 5, 1, 00010000",
            "00000000, 6, 1, 00100000",
            "00000000, 7, 1, 01000000",
            "00000000, 8, 1, 10000000",

            "11111111, 1, 0, 11111110",
            "11111111, 2, 0, 11111101",
            "11111111, 3, 0, 11111011",
            "11111111, 4, 0, 11110111",
            "11111111, 5, 0, 11101111",
            "11111111, 6, 0, 11011111",
            "11111111, 7, 0, 10111111",
            "11111111, 8, 0, 01111111",
    })
    void updateBit(String numStr, int i, int bit, String expectedStr) {
        // Given
        var num = Integer.parseInt(numStr, 2);
        // When
        var actual = c5BitManipulation.updateBit(num, i, bit == 1);
        // Then
        var expected = Integer.parseInt(expectedStr, 2);
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void insertion() {
        // Given
        int n = 0b10000000000;
        int m = 0b10011;
        int i = 2;
        int j = 6;

        // When
        var actual = c5BitManipulation.insertion(n, m, i, j);

        // Then
        assertThat(actual).isEqualTo(0b10001001100);
    }

    @ParameterizedTest
    @CsvSource({
            "0.03125, 0.00001",
            "0.0625, 0.0001",
            "0.125, 0.001",
            "0.25, 0.01",
            "0.375, 0.011",
            "0.4375, 0.0111",
            "0.5, 0.1",
            "0.75, 0.11",
            "0.875, 0.111",
            "0.9375 , 0.1111",
    })
    void binaryToString(double d, String expected) {
        // When
        var actual = c5BitManipulation.binaryToString(d);
        // Then
        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void flipBitToWin() {
        // Given
        var input = 0b11011101111;
        // When
        var actual = c5BitManipulation.flipBitToWin(input);
        // Then
        assertThat(actual).isEqualTo(8);
    }
}