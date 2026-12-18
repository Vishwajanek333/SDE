package JAVA;

public class Type_Cast {
    public static void main(String[] args) {
        int a = 10;
        double b = 20.5;

        // Implicit type casting // narrow conversion
        double c = a + b; // int is automatically converted to double
        System.out.println("Result of implicit type casting: " + c);
        System.out.println( );

        // Explicit type casting // widening conversion
        int d = (int) b; // double is explicitly converted to int
        System.out.println("Result of explicit type casting: " + d);
    }

    
}
