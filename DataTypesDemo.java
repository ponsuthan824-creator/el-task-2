import java.util.Scanner;

// Demonstrates primitive data types, input, operations, casting, and variables
public class DataTypesDemo {

    // Static variable (shared by all objects)
    static int staticCount = 10;

    // Instance variable (belongs to object)
    int instanceValue = 20;

    public static void main(String[] args) {

        // Local variables (exist only inside this method)

        // Primitive data types with memory usage
        byte b = 10;          // 1 byte
        short s = 100;        // 2 bytes
        int i = 1000;         // 4 bytes
        long l = 100000L;     // 8 bytes
        float f = 12.5f;      // 4 bytes
        double d = 25.75;     // 8 bytes
        char c = 'A';         // 2 bytes
        boolean flag = true;  // 1 bit (logical)

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        // Accept user input
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Handle invalid input (division by zero)
        if (num2 == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {
            // Arithmetic operations
            int sum = num1 + num2;
            int diff = num1 - num2;
            int prod = num1 * num2;
            double div = (double) num1 / num2; // Type casting

            // Formatted output
            System.out.printf("Sum = %d%n", sum);
            System.out.printf("Difference = %d%n", diff);
            System.out.printf("Product = %d%n", prod);
            System.out.printf("Division = %.2f%n", div);
        }

        // Type casting examples
        double bigValue = 99.99;
        int smallValue = (int) bigValue; // Explicit casting

        System.out.println("After casting double to int: " + smallValue);

        // Access static and instance variables
        DataTypesDemo obj = new DataTypesDemo();
        System.out.println("Static Variable: " + staticCount);
        System.out.println("Instance Variable: " + obj.instanceValue);

        sc.close();
    }
}