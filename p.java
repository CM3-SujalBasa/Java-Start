import java.util.ArrayList;
import java.util.Scanner;
public class p {
    public static int acc = 25000;
    public static String accno = "A100";
    public static String pass = "123$";
    public static String acc1,pass1;
    public static ArrayList<String> accinfo = new ArrayList<>();
    public static Scanner sc =new Scanner(System.in);
    public static int j=0;
    public static void main(String args[])    {
        int i=0;
        System.out.print("ENter the acc no: ");
        acc1 = sc.nextLine();
        System.out.print("ENter the password: ");
        pass1=sc.nextLine();

        if((acc1.equals(accno)) && (pass1.equals(pass)))
        {
            do{
            System.out.print("===============Welcome==================\n"+
                "1.  Deposite\n"+
                "2. Withdraw\n"+
                "3. Balance\n"+
                "4. Mini Statement\n"+
                "5. Exit\n Entered value ="
            );
            i=sc.nextInt();
            if (i!=5) {
                bal(i);   
            }
        }while(i!=5);
        }else{
            System.out.print("Thank You!!! Visit again!!!");
        }
    }
    
    public static void bal(int i){
        switch (i) {
            case 1:
                System.out.print("Enter the deposite amount");
                j=sc.nextInt();
                if(j>0){
                    acc+=j;
                    accinfo.add("=========\n Deposit amount : "+j+" Total amount = "+acc);
                    System.out.print("The total amount after deposite is = "+acc);
                }else{
                    System.out.print("Amount must be greater than 0");
                }
                break;
            
            case 2:
                System.out.print("Enter the Withdraw amount");
                j=sc.nextInt();
                if(j>0){
                    acc-=j;
                    accinfo.add("=========\nWithdraw amount : "+j+" Total amount = "+acc);
                    System.out.print("The total amount after withdraw is = "+acc);
                }else{
                    System.out.print("Amount must be greater than 0");
                }
                break;
            
            case 3:
                    accinfo.add("=========\nTotal Balance = "+acc);
                    System.out.print("The Total Balance = "+acc);
                break;
            
            case 4:
                    System.out.print("==============\nMini Statement=======\n");
                    for (String k : accinfo) {
                        System.out.print(k);
                    }
                break;
            
            case 5:
                    System.out.print("\n=================Visit Again Thank You!!!!=====================");
                break;
        
            default:
                System.out.print("Please enter only 1 to 5 options!!!");
                break;
        }
    }
}
