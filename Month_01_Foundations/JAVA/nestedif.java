package JAVA;
public class nestedif {
    public static void main(String[] args){
        boolean isLoggedIn = true;
        boolean hasPermission = true;

        if(isLoggedIn){
            if(hasPermission){
                System.out.println("Access granted");
            }
            else{
                System.out.println("Permission denied");
            }
        }else{
            System.out.println("please login");
        }
        

    }
}