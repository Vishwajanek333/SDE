package java_practical;
import java.util.Scanner;
public class rev {
    public static void main(String[ ] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name");
        String name = sc.nextLine();

        System.out.print("Enter your age:");
        int age = sc.nextInt();

        System.out.println("Name :" + name );
        System.out.println("Age : " + age);

        sc.close();

        Scanner sc1 = new Scanner(System.in);
        System.out.println("enter your city");
        String city = sc1.nextLine();
        System.out.println("City : " + city);
        sc1.close();

    }
    
}
