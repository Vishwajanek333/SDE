package JAVA;
import java.util.Scanner;

public class Stude_Swtich{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);{
            int marks = sc.nextInt();

            if(marks>=85){
                System.out.println("A+");
            }
            else if(marks>=75){
                System.out.println("B+");
            }
            else if(marks>=65){
                System.out.println("C+");
            }
            else {
                System.out.println("try your best n next test");
            }

        }
        sc.close();
    }

}
