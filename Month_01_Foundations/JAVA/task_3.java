package JAVA;
import java.util.Scanner;
public class task_3 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter your salary");
        double salary = sc.nextDouble();

        System.out.println(salary *12);
        sc.close();
    }
    
}
