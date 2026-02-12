package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayNumber array = new ArrayNumber(15);
        array.into(25);
        array.into(13);
        array.into(17);
        array.into(20);
        array.into(22);
        array.into(11);
        array.into(9);
        array.into(45);
        array.into(32);
        array.into(24);
        array.into(7);
        array.into(21);
        array.into(1);
        array.into(28);
        array.into(39);

        array.print();
        array.numberSorter();
        array.print();
        array.maxAndMin();

    }

}