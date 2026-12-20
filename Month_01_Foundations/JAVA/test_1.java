package JAVA;
import java.util.Scanner;

public class test_1 {
    public static void main(String[] args){
        char ch ='a';
        int a = ch;
        System.out.println(a);
    
    }
    static class test_2{
     public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int age = sc.nextInt();
        String goal = sc.nextLine();
        System.out.println(name + " "+ age + " "+ goal);
        sc.close();
    }

}
}

