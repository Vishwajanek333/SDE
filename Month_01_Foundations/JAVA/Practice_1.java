package JAVA;

public class Practice_1 {

    // print your name and carrer goal 
    public static void main(String[] args){
        String name = "Vishwa";
        String carrer_goal ="SDE IN AMAZON";
        System.out.println(name + " "+ carrer_goal);
    }

    
}
class Practice_2{
    public static void main(String[]args){
        int a = 10;
        int b = 20;
        System.out.println(a+b);
        
    }
}
class Practice_3{ // area rectangle
    public static void main(String[]args){
        int a =10;
        int b = 20;
        int area = a*b;
        System.out.println(area);
    }
}
class Practice_4{ // simple interest
    public static void main(String[]args){
        int p = 1000;
        int r = 5;
        int t = 2;
        int simple_Interest = (p*r*t)/100;
        System.out.println(simple_Interest);
    }

}
class Practice_5{
    public static void main(String[]args){
        int c =23;
        double f = (c*9/5)+32;
        System.out.println(f);
 }
}
class Practice_6{
    public static void main(String[]args){
        int a = 10; //with using third variable
        int b = 20;
        int temp =a;
        a = b;
        b =temp;
        System.out.println(a + " "+ b);
        int x=40; // without using third variable
        int y=30;
        x = y+x;
        y = x-y;
        x = x-y;
        System.out.println(x + " "+ y);
    }
}
class Practice_7{
    public static void main(String[]args){
        int arr[]={10,240,305, 10056, 1000};
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                System.out.println(arr[i]);
            }
        }
    }
}