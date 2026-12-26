import java.io.*;
import java.util.*;
/*
Initial Balance = ₹25,000

Menu

1 Deposit
2 Withdraw
3 Balance
4 Mini Statement
5 Exit

Rules:

Cannot withdraw negative money.
Cannot withdraw more than balance.
Deposit must be positive.

Print every transaction.
*/
class atm{
    public static int bal=25000;
    public static String acc="101";
    public static String pass1="abc123$";
    public static Scanner sc=new Scanner(System.in);
    public static String accno,pass;
    public static ArrayList<String> accinfo = new ArrayList<>();
    public static int j=0;
    public static void main(String[] args){
        int i;
        System.out.print("Enter the account no:");
        accno= sc.nextLine();
        System.out.print("Enter the password:");
        pass= sc.nextLine();
        if ((accno.equals(acc) && pass.equals(pass1))) {
                do{
                System.out.print("\n========================================\n1 Deposit\r\n" + //
                                "2 Withdraw\r\n" + //
                                "3 Balance\r\n" + //
                                "4 Mini Statement\r\n" + //
                                "5 Exit\r\n========================================\n");
                System.out.print("Enter the option: ");
                i=sc.nextInt();
                if (i!=5) {
                    bal1(i);
                }
                }while(i!=5);
                System.out.print("\n!!!THANK YOU FOR VISITING!!!");
        }else{
            System.out.print("\n!!!Account no. or Password is not Valid!!!");
        }
    }
    public static void bal1(int i1) {
        switch (i1) {
            case 1:
                System.out.print("Enter the amount to deposit:");
                j=sc.nextInt();
                if (j>0) {
                    bal+=j;
                    accinfo.add("Deposit: +"+String.valueOf(j)+" Balance: "+String.valueOf(bal)+"\n");
                    System.out.print("\nThe total amount = "+bal);
                }else{
                    System.out.print("Enter amount greater than 0!!!");
                }
                break;
            case 2:
                System.out.print("Enter the amount to withdraw:");
                j=sc.nextInt();
                if(j<0){
                    System.out.print("Enter amount greater than 0!!!");
                }else if (j<=bal) {
                    bal=bal-j;   
                    accinfo.add("Withdraw: -"+String.valueOf(j)+" Balance: "+String.valueOf(bal)+"\n");
                    System.out.print("\nThe total amount = "+bal);
                }
                else{
                    System.out.print("The amount is insufficient!!!");
                }
                break;
            case 3:
                accinfo.add("Balance: +"+String.valueOf(bal)+"\n");
                System.out.print("The total amount = "+bal);
                break;
            case 4:
                System.out.println("\n-----------Mini-Statement---------");
                System.out.print("\nAccount holder -: Sujal S. Basa\n");
                for (String k : accinfo) {
                    System.out.print(k);
                }
                break;
            case 5:
                System.out.print("\nThank You!!! \n See You Soon!!!");
                break;
            default:
                System.out.print("\n Please enter only (1-5) options!!!");
                break;
        }
    }
}