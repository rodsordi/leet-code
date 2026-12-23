package br.com.study.cracking_interviews;

import br.com.study.data_structure.LinkedList;

import java.util.List;

public class C2_LinkedList {

    private LinkedList linkedList;

    public void init(int ... elements) {
        linkedList = new LinkedList();
        if (elements != null)
            for (int i = elements.length - 1; i >= 0; i--)
                linkedList.appendToHead(elements[i]);
    }

    public List<Integer> asList() {
        return linkedList.asList();
    }

    /**
     * Remove Dups: Write code to remove duplicates from an unsorted linked list.
     * FOLLOW UP
     * How would you solve this problem if a temporary buffer is not allowed?
     * problem: 106
     * solution: 220
     */
    public void removeDups() {
        linkedList.removeDups();
    }

    /**
     * Return Kth to Last: Implement an algorithm to find the kth to last element of a singly linked list.
     * problem: 106
     * solution: 221
     */
    public int p2_Return_Kth_to_Last(int kth) {
        return linkedList.getKthToLast(kth);
    }
}
