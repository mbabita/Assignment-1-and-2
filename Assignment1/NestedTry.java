package Assignment1;

public class NestedTry {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            try {
                System.out.println(numbers[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Inner catch: Array index is out of bounds!");
            }
            int a = 10;
            int b = 0;
            int result = a / b; // may throw ArithmeticException
            System.out.println(result);
        }catch (ArithmeticException e) {
            System.out.println("Outer catch: Cannot divide by zero!");
        }
        System.out.println("Program continues after nested try-catch.");

    }
}
