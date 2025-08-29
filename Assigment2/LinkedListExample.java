package Assigment2;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Eva");

        String thirdName = names.get(2);

        System.out.println("The 3rd name in the LinkedList is: " + thirdName);
    }
}
