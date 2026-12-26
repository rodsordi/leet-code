package br.com.study.cracking_interviews;

import br.com.study.data_structure.cutom.SetOfStacks;
import br.com.study.data_structure.cutom.StackWithMin;
import br.com.study.data_structure.cutom.ThreeStacks1Array;


public class C3StacksAndQueues {

    /**
     * Three in One: Describe how you could use a single array to implement three stacks.
     * problem: 110
     * solution: 239
     */
    public ThreeStacks1Array getThreeStacks1Array(int aSize, int bSize, int cSize) {
        return new ThreeStacks1Array(aSize, bSize, cSize);
    }

    /**
     * Stack Min: How would you design a stack which, in addition to push and pop, has a function min which returns the minimum element? Push, pop and min should all operate in 0(1) time.
     * problem: 110
     * solution: 244
     */
    public StackWithMin stackMin() {
        return new StackWithMin();
    }

    /**
     * Stack of Plates: Imagine a (literal) stack of plates. If the stack gets too high, it might topple. Therefore, in real life, we would likely start a new stack when the previous stack exceeds some threshold. Implement a data structure SetOfStacks that mimics this. SetOfStacks should be composed of several stacks and should create a new stack once the previous one exceeds capacity. SetOfStacks .push() and SetOfStacks .pop() should behave identically to a single stack (that is, pop( ) should return the same values as it would if there were just a single stack).
     * FOLLOW UP
     * Implement a function popAt( int index) which performs a pop operation on a specific sub-stack.
     * problem: 111
     * solution: 245
     */
    public SetOfStacks stackOfPlates(int threshould) {
        return new SetOfStacks(threshould);
    }
}
