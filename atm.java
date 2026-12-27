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
    public static int acc = 25000;
    public static String accno = "A100";
    public static String pass = "123$";
    public static String acc1,pass1;
    public static ArrayList<String> accinfo = new ArrayList<>();
    public static Scanner sc =new Scanner(System.in);
    public static int j=0;
    public static void main(String args[])    {
        int i=0;
        System.out.print("Enter the acc no: ");
        acc1 = sc.nextLine();
        System.out.print("Enter the password: ");
        pass1=sc.nextLine();

        if((acc1.equals(accno)) && (pass1.equals(pass)))
        {
            do{
            System.out.print("\n===============Welcome==================\n"+
                "1.  Deposite\n"+
                "2. Withdraw\n"+
                "3. Balance\n"+
                "4. Mini Statement\n"+
                "5. Exit\n Entered value ="
            );
            i=sc.nextInt();
            if (i!=5) {
                bal(i);   
            }else{
                System.out.print("Thank You please visit again!!!");
            }
        }while(i!=5);
        }else{
            System.out.print("Username or Password is not right!!!!!");
        }
    }
    
    public static void bal(int i){
        switch (i) {
            case 1:
                System.out.print("\nEnter the deposite amount: ");
                j=sc.nextInt();
                if(j>0){
                    acc+=j;
                    accinfo.add("=========\n Deposit amount : "+j+" Total amount = "+acc);
                    System.out.print("\nThe total amount after deposite is = "+acc);
                }else{
                    System.out.print("\nAmount must be greater than 0");
                }
                break;
            
            case 2:
                System.out.print("\nEnter the Withdraw amount: ");
                j=sc.nextInt();
                int t =acc;
                ArrayList<String> arr = new ArrayList<>();
                int go=0;
                if (j>0) go+=1 ; else arr.add("\n Withdraw amount must be greater than 0!!!!");
                if (j<=acc) go+=1 ; else arr.add("\n The Withdraw amount is greater than balance!!!!"+
                                                "\n Current Balance= "+acc);
                if ((t-j)>=25000) go+=1 ; else arr.add("\n Minimum Amount in account must be 25000!!!"+
                                                        "\n Current Balance= "+acc);
                
                if(go==3){
                    acc-=j;
                    accinfo.add("=========\nWithdraw amount : "+j+" Total amount = "+acc);
                    System.out.print("\nThe total amount after withdraw is = "+acc);
                }else{
                    for (String x : arr) {
                        System.out.print(x);
                    }
                }
                break;
            
            case 3:
                    accinfo.add("=========\nTotal Balance = "+acc);
                    System.out.print("\nThe Total Balance = "+acc);
                break;
            
            case 4:
                    System.out.print("==============\nMini Statement=======\n");
                    for (String k : accinfo) {
                        System.out.print(k);
                    }
                break;
        
            default:
                System.out.print("\nPlease enter only 1 to 5 options!!!");
                break;
        }
    }
}