package org.example;

public class ArrayNumber {
    private int[] a;
    private int n;
    private int maxNumber;
    private int minNumber;

    public ArrayNumber(int m) {
        a = new int[m];
        n = 0;
    }

    public void into(int value) {
        a[n] = value;
        n++;
    }

    public void print() {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    private void swap(int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public void numberSorter() {
        for (int out = n - 1; out > -1; out--) {

            for (int in = 0; in < out; in++) {
                if (a[in] > a[in + 1])
                    swap(in, in + 1);
            }
        }
    }

    public void maxAndMin() {
        maxNumber = a[0];
        minNumber = a[0];

        for (int i = 1; i < a.length; i++) {

            if (a[i] < maxNumber) {
                minNumber = a[i];
            }

            if (a[i] > maxNumber) {
                maxNumber = a[i];
            }

        }
        System.out.println(maxNumber + " " + minNumber);
    }
}
