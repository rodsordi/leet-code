package br.com.study.data_structure.cutom;

import br.com.study.data_structure.Stack;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
public class SetOfStacks {

    private final int threshold;

    private Map<Integer, StackWrapper> stacks = new HashMap<>();

    private int currentIndex = -1;

    public void push(int data) {
        if (currentIndex == -1)
            stacks.put(++currentIndex, new StackWrapper(threshold));

        var stackWrapper = stacks.get(currentIndex);
        if (stackWrapper.isFull()) {
            stackWrapper = new StackWrapper(threshold);
            stacks.put(++currentIndex, stackWrapper);
        }
        stackWrapper.push(data);
    }

    public int pop() {
        if (currentIndex == -1)
            throw new Stack.EmptyStackException();

        var stackWrapper = stacks.get(currentIndex);
        if (!stackWrapper.isEmpty())
            return stackWrapper.pop();
        else {
            currentIndex--;
            return pop();
        }

    }

    public int popAt(int index) {
        var stack = stacks.get(index);
        return stack.pop();
    }

    @RequiredArgsConstructor
    public static class StackWrapper {
        private final Stack stack;
        private final int threshold;
        private int stackSize;

        public StackWrapper(int threshold) {
            stack = new Stack();
            this.threshold = threshold;
        }

        public boolean isFull() {
            return stackSize >= threshold;
        }

        public boolean isEmpty() {
            return stackSize == 0;
        }

        public void push(int data) {
            stackSize++;
            stack.push(data);
        }

        public int pop() {
            stackSize--;
            return stack.pop();
        }
    }
}
