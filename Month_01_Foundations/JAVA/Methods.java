package JAVA;

public class Methods {

    static void add(int a, int b){
        int result = a+b;
        System.out.println(result);
    }

    public static void main(String[]args){
        add(45,34);
        add(67,23);
    }
    
}
// Note method with return value means in place void : int /float .

class Methods_2{
     
    static void subtract(int a, int b){
        int result = a-b;
        System.out.println(result);
    }
    static void  multiply( int a, int b){
        int result_2 = a*b;
        System.out.println(result_2);
    }
    static void divide(float a , float b){
        double result_3 = a/b;
        System.out.println(result_3);
    }
    public static void main(String[] args) {
        subtract(50, 30);
        multiply(45,56 );
        divide(345,45);
    }
    }

    class methods{
        static int add(int a , int b){
            return a+b;
        }
        public static void main(String[] args) {
            int result = add(15,35);
            System.out.println(result);
        }
    }
class employee{
    String employeeName = "Vishwa J";
    static String company ="AMAZON";

    String display(){
        System.out.println(employeeName);
        System.out.println(company);
        return employeeName;
    }
    public static void main(String[] args) {
    employee emp = new employee();
    emp.display();


    }
}


