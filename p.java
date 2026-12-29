import java.util.ArrayList;
import java.util.Scanner;
public class p {
    public static final String us = "admin";
    public static final String pass = "java123";
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("ENter the username: ");
        String us1 = sc.nextLine();
        System.out.print("ENter the password: ");
        String pass1 = sc.nextLine();
        
        if(!userv(us1)) {
            System.out.print("User Not Found!!!");
        }else if(!passv(pass1)){
            System.out.println("Wrong Password!!!");
        }
        else{
            System.out.print("Login Successfully!!!");
        }
    }
    public static boolean userv(String u){
        return (us.equals(u))? true : false;
    }
    public static boolean passv(String p){
        return (pass.equals(p))? true : false;
    }
}
