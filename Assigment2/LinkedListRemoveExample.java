package Assigment2;

import java.util.LinkedList;

public class LinkedListRemoveExample {
    public static void main(String[] args) {
        LinkedList<String> animals = new LinkedList<>();

        // Add animals
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Lion");
        animals.add("Tiger");
        animals.add("Elephant");

        System.out.println("Original LinkedList: " + animals);

        // Remove first and last elements
        animals.removeFirst();
        animals.removeLast();

        System.out.println("After removing first and last: " + animals);

    }
}
