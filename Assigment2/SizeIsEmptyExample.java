package Assigment2;

import java.util.ArrayList;

public class SizeIsEmptyExample {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        System.out.println("Is the list empty? " + list.isEmpty());
        System.out.println("Size of list: " + list.size());

        list.add("Apple");
        list.add("Banana");

        System.out.println("\nAfter adding elements:");
        System.out.println("Is the list empty? " + list.isEmpty());
        System.out.println("Size of list: " + list.size());
    }
}
