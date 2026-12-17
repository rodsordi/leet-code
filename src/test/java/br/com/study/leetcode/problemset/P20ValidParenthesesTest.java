package br.com.study.leetcode.problemset;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class P20ValidParenthesesTest {

    private P20ValidParentheses p20ValidParentheses;

    @BeforeEach
    void beforeEach() {
        p20ValidParentheses = new P20ValidParentheses();
    }

    @Test
    void example1() {
        // Given
        var s = "()";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isTrue();
    }

    @Test
    void example2() {
        // Given
        var s = "()[]{}";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isTrue();
    }

    @Test
    void example3() {
        // Given
        var s = "(]";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example4() {
        // Given
        var s = "([])";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isTrue();
    }

    @Test
    void example5() {
        // Given
        var s = "([)]";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example6() {
        // Given
        var s = "([])[]{[()]}";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isTrue();
    }

    @Test
    void example7() {
        // Given
        var s = "([])[]{[()}]";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example8() {
        // Given
        var s = "()]";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example9() {
        // Given
        var s = "[";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example10() {
        // Given
        var s = "((";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }

    @Test
    void example11() {
        // Given
        var s = "[[[[[[[[[[[";
        // When
        var actual = p20ValidParentheses.isValid(s);
        // Then
        assertThat(actual)
                .isFalse();
    }
}