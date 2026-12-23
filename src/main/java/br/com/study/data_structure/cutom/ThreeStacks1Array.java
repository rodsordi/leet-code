package br.com.study.data_structure.cutom;

import br.com.study.data_structure.Stack;

public class ThreeStacks1Array {

    private final int[] array;

    private final int botLimitA;
    private final int topLimitA;
    private int curA;

    private final int botLimitB;
    private final int topLimitB;
    private int curB;

    private final int botLimitC;
    private final int topLimitC;
    private int curC;

    public ThreeStacks1Array(int aSize, int bSize, int cSize) {
        array = new int[aSize + bSize + cSize];

        botLimitA = -1;
        botLimitB = aSize - 1;
        botLimitC = aSize + bSize - 1;

        topLimitA = aSize - 1;
        topLimitB = aSize + bSize - 1;
        topLimitC = aSize + bSize + cSize - 1;

        curA = botLimitA;
        curB = botLimitB;
        curC = botLimitC;
    }

    public int popA() {
        if (curA == botLimitA)
            throw new Stack.EmptyStackException();
        return array[curA--];
    }

    public int popB() {
        if (curB == botLimitB)
            throw new Stack.EmptyStackException();
        return array[curB--];
    }

    public int popC() {
        if (curC == botLimitC)
            throw new Stack.EmptyStackException();
        return array[curC--];
    }

    public void pushA(int data) {
        if (curA >= botLimitA && curA < topLimitA)
            array[++curA] = data;
        else
            throw new RuntimeException();
    }

    public void pushB(int data) {
        if (curB >= botLimitB && curB < topLimitB)
            array[++curB] = data;
        else
            throw new RuntimeException();
    }

    public void pushC(int data) {
        if (curC >= botLimitC && curC < topLimitC)
            array[++curC] = data;
        else
            throw new RuntimeException();
    }

    public int peekA() {
        if (curA == topLimitA)
            throw new Stack.EmptyStackException();
        return array[curA];
    }

    public int peekB() {
        if (curB == topLimitB)
            throw new Stack.EmptyStackException();
        return array[curB];
    }

    public int peekC() {
        if (curC == topLimitC)
            throw new Stack.EmptyStackException();
        return array[curC];
    }

    public boolean isAEmpty() {
        return curA == botLimitA;
    }

    public boolean isBEmpty() {
        return curB == botLimitB;
    }

    public boolean isCEmpty() {
        return curC == botLimitC;
    }
}
