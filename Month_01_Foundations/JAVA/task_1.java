package JAVA;

import java.util.Scanner;
public class task_1 {
    public static void main(String[]args){
        Scanner sc  = new Scanner(System.in);

        System.out.println("enter your name");
        String name  =sc.nextLine();
        System.out.println("age");
        int age = sc.nextInt();
        System.out.println("my city");
        String city = sc.nextLine();
        System.out.println("float value");
        float f = sc.nextFloat();

    System.out.println("name :" + name);
    System.out.println("age :" + age);
    System.out.println("city :" + city);
    System.out.println("float value :" + f);
    sc.close();
    }

    
}
