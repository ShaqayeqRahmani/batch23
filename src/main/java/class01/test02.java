package class01;

public class test02 {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        // Swapping values without using a temporary variable
        a = a + b; // a now becomes 15
        b = a - b; // b becomes 5
        a = a - b; // a becomes 10

        System.out.println("After swapping:");
        System.out.println("a = " + a); // Outputs 10
        System.out.println("b = " + b); // Outputs 5
    }
}
