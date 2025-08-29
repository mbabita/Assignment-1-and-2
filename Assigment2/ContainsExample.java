package Assigment2;

import java.util.ArrayList;

public class ContainsExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        // Add fruits
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        // Check if "Mango" exists
        if (fruits.contains("Mango")) {
            System.out.println("Mango is present in the list.");
        } else {
            System.out.println("Mango is NOT present in the list.");
        }
    }
}
