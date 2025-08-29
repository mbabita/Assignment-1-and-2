package Assigment2;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 10; i++){
            numbers.add(i * 10);
        }
        System.out.println("ArrayList elements: ");
        for (int num : numbers){
            System.out.println(num);
        }
    }
}
