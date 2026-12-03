package java_practical;
import java.util.Scanner;
public class task_5 {
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        double area = length * width;

        System.out.println("Area = " + area);

        sc.close();

    }
    
}
