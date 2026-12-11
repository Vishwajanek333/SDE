package java_practical.DSA.Arrays;

public class array_1 {
    public static void main(String [] args) {
        int number[] = {10,20,30,40,50};

        System.out.println(number[0]);
        System.out.println(number[2]);
        System.out.println(number[3]);
        System.out.println(number[4]);

    }
}

class Main {
     public static void main(String[] args){
        int number[] = {10,20,30,40,50};

        for(int i=0; i<number.length; i++){
            System.out.println(number[i]);
        }

    }
} 
/*To run below program 
1. compile : javac java_practical\DSA\Arrays\array_1.java
2. run : java java_practical.DSA.Arrays.Main
  */

// task

class ArraySum {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Sum: " + sum);
    }
}