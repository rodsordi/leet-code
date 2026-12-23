package br.com.study.data_structure;

public class ListSort {

    public static void bubbleSort(int[] ints) {
        for (var i = 0; i < ints.length - 1; i++) {
            for (var j = 0; j < ints.length - 1 - i; j++) {
                if (ints[j] > ints[j + 1]) {
                    var aux = ints[j + 1];
                    ints[j + 1] = ints[j];
                    ints[j] = aux;
                }
            }
        }
    }

    public static void selectionSort(int[] ints) {
        for (var i = 0; i < ints.length - 1; i++) {
            var minIndex = i;
            for (var j = i + 1; j < ints.length; j++) {
                if (ints[minIndex] > ints[j])
                    minIndex = j;
            }
            var aux = ints[minIndex];
            ints[minIndex] = ints[i];
            ints[i] = aux;
        }
    }

    public static void insertionSort(int[] ints) {
        for (var i = 0; i < ints.length; i++) {
            var current = ints[i];
            var j = i - 1;
            while (j >= 0 && ints[j] > current) {
                ints[j + 1] = ints[j];
                j--;
            }
            ints[j + 1] = current;
        }
    }
}
