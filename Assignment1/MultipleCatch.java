package Assignment1;

public class MultipleCatch {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            System.out.println(a / b); // may throw ArithmeticException

            String str = null;
            System.out.println(str.length());
        }catch (ArithmeticException e){
            System.out.println("Arithmetic Error: " + e.getMessage());
        }catch (NullPointerException e){
            System.out.println("Null Pointer Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Some other exception occurred: " + e.getMessage());
        }
        System.out.println("Program continues after multiple catch blocks.");
    }
}
