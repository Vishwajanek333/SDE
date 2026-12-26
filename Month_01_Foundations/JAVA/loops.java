package JAVA;
import java.util.Scanner;

public class loops {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in); // while loop
    
        String password = "";
while (!password.equals("secret123")) {
    System.out.print("Enter password: ");
    password = sc.nextLine();
}
System.out.println("Access Granted!");
sc.close();

    } 
    
}
class loops_2{
    public static void main(String[]args){
        int i ,j;
        for(i=3;i>=1;i--){
            for(j=1;j<=i;j++){
                System.out.print("*");
            }
        
        System.out.println();
        }
    }
}
class loops_3{
    public static void main(String[]args){
        for(int i=10;i>=1;i--){
            System.out.print(i + " ");
        }
    }
}
class loops_4{
    public static void main(String[]args){
        for(int i=1;i<=5;i++){
         for(int j=1;j<=i;j++){
            System.out.print(j +" ");
         }
          System.out.println();
        }
    }
}

class loops_5{
    public static void main(String[]args){
        for(int i=1;i<=5;i++){
            for(int j=5;j>=i;j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}

