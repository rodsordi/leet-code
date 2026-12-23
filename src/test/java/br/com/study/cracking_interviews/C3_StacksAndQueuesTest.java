package br.com.study.cracking_interviews;

import br.com.study.data_structure.Stack;
import br.com.study.data_structure.cutom.StackWithMin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class C3_StacksAndQueuesTest {

    private C3_StacksAndQueues c3StacksAndQueues;

    @BeforeEach
    void beforeEach() {
        c3StacksAndQueues = new C3_StacksAndQueues();
    }

    @Test
    void test_three_stacks_1_array() {
        // Given
        var stacks = c3StacksAndQueues.getThreeStacks1Array(3, 3 ,3);

        // Then
        assertTrue(stacks.isAEmpty());
        assertTrue(stacks.isBEmpty());
        assertTrue(stacks.isCEmpty());

        // When
        stacks.pushA(1);
        stacks.pushB(2);
        stacks.pushC(3);

        // Then
        assertThat(stacks.peekA()).isEqualTo(1);
        assertThat(stacks.peekB()).isEqualTo(2);
        assertThat(stacks.peekC()).isEqualTo(3);

        // When
        var actualA = stacks.popA();
        var actualB = stacks.popB();
        var actualC = stacks.popC();

        // Then
        assertThat(actualA).isEqualTo(1);
        assertThat(actualB).isEqualTo(2);
        assertThat(actualC).isEqualTo(3);

        // And
        assertTrue(stacks.isAEmpty());
        assertTrue(stacks.isBEmpty());
        assertTrue(stacks.isCEmpty());

        // And
        assertThrows(Stack.EmptyStackException.class, stacks::popA);
        assertThrows(Stack.EmptyStackException.class, stacks::popB);
        assertThrows(Stack.EmptyStackException.class, stacks::popC);

        // A section

        // When
        stacks.pushA(1);
        stacks.pushA(2);
        stacks.pushA(3);

        // Then
        assertThrows(RuntimeException.class, () -> stacks.pushA(4));

        // When - Then
        actualA = stacks.popA();
        assertThat(actualA).isEqualTo(3);
        actualA = stacks.popA();
        assertThat(actualA).isEqualTo(2);
        actualA = stacks.popA();
        assertThat(actualA).isEqualTo(1);

        // B section

        // When
        stacks.pushB(1);
        stacks.pushB(2);
        stacks.pushB(3);

        // Then
        assertThrows(RuntimeException.class, () -> stacks.pushB(4));

        // When - Then
        actualB = stacks.popB();
        assertThat(actualB).isEqualTo(3);
        actualB = stacks.popB();
        assertThat(actualB).isEqualTo(2);
        actualB = stacks.popB();
        assertThat(actualB).isEqualTo(1);

        // C section

        // When
        stacks.pushC(1);
        stacks.pushC(2);
        stacks.pushC(3);

        // Then
        assertThrows(RuntimeException.class, () -> stacks.pushC(4));

        // When - Then
        actualC = stacks.popC();
        assertThat(actualC).isEqualTo(3);
        actualC = stacks.popC();
        assertThat(actualC).isEqualTo(2);
        actualC = stacks.popC();
        assertThat(actualC).isEqualTo(1);
    }

    @Test
    void stackMinTest() {
        // Given
        var stackWithMin = c3StacksAndQueues.stackMin();
        assertThrows(StackWithMin.EmptyStackException.class, stackWithMin::getMin);

        // When - Then - push
        stackWithMin.push(3);
        assertThat(stackWithMin.peek()).isEqualTo(3);
        assertThat(stackWithMin.getMin()).isEqualTo(3);

        // And
        stackWithMin.push(4);
        assertThat(stackWithMin.peek()).isEqualTo(4);
        assertThat(stackWithMin.getMin()).isEqualTo(3);

        // And
        stackWithMin.push(2);
        assertThat(stackWithMin.peek()).isEqualTo(2);
        assertThat(stackWithMin.getMin()).isEqualTo(2);

        // And
        stackWithMin.push(6);
        assertThat(stackWithMin.peek()).isEqualTo(6);
        assertThat(stackWithMin.getMin()).isEqualTo(2);

        // When - Then - pop
        assertThat(stackWithMin.pop()).isEqualTo(6);
        assertThat(stackWithMin.peek()).isEqualTo(2);
        assertThat(stackWithMin.getMin()).isEqualTo(2);

        // And
        assertThat(stackWithMin.pop()).isEqualTo(2);
        assertThat(stackWithMin.peek()).isEqualTo(4);
        assertThat(stackWithMin.getMin()).isEqualTo(3);

        // And
        assertThat(stackWithMin.pop()).isEqualTo(4);
        assertThat(stackWithMin.peek()).isEqualTo(3);
        assertThat(stackWithMin.getMin()).isEqualTo(3);

        // And
        assertThat(stackWithMin.pop()).isEqualTo(3);
        assertThrows(StackWithMin.EmptyStackException.class, stackWithMin::peek);
        assertThrows(StackWithMin.EmptyStackException.class, stackWithMin::getMin);
    }

    @Test
    void stackOfPlates() {
        // Given
        var stackOfPlates = c3StacksAndQueues.stackOfPlates(3);
        for (var i = 1; i <= 9; i++)
            stackOfPlates.push(i);

        // When - Then
        var actual = stackOfPlates.popAt(0);
        assertThat(actual).isEqualTo(3);
        // And
        actual = stackOfPlates.popAt(1);
        assertThat(actual).isEqualTo(6);
        // And
        actual = stackOfPlates.popAt(2);
        assertThat(actual).isEqualTo(9);

        // When - Then
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(8);
        // And
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(7);
        // And
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(5);
        // And
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(4);
        // And
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(2);
        // And
        actual = stackOfPlates.pop();
        assertThat(actual).isEqualTo(1);
    }
}