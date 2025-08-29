package Assignment1;

public class Finally {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // risky operation
            System.out.println("Result: " + result);
        }catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
        }finally {
            System.out.println("This block always executes.");
        }

        System.out.println("Program continues after finally block.");
    }
}
