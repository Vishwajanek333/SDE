package JAVA;
import java.util.Scanner;
public class task_4 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println(num % 2==0 ? "even" : "odd");
   sc.close();
    }    
}
