
import java.util.Scanner;


public class BankAccount 
{
    
    private  double balance;
    public BankAccount(double balance)
    {
        this.balance=balance;
    }
   
   
    public void deposit(double amount)
    {
         if(amount>0)
         {       
             balance+=amount;
              
         }
       
     
    }
    
    public boolean withdraw(double amount)
    {
        if(amount<balance&&amount>0)
        {
        balance-=amount;
      return true;
   }
      return false;  
}
    public double checkbalance()
    {
        return balance;
    }
    
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        BankAccount bc=new BankAccount(1000);
        while(true)
        {
            System.out.println("1.Deposit");
            System.out.println("2.withdraw");
            System.out.println("3.checkbalance");
            System.out.println("4.exit");
            System.out.println("enter the choice:");
            int choice=sc.nextInt();
            switch(choice)
                    {
                case 1:
                {
                    System.out.println("enter the deposit amount:");
                    double deposit1=sc.nextDouble();
                  bc.deposit(deposit1);
                    System.out.println("amount is  deposited");
                    break;
                }
                case 2:
                { 
                    System.out.println("enter the withdraw amount:");
                    double withdraw=sc.nextDouble();
                    if(bc.withdraw(withdraw))
                    {
                        System.out.println("withdraw is done");
                    }
                    else
                    {
                        System.out.println("no withdraw failure");
                    }
                    break;
                    
                }
                case 3:
                {
                    System.out.println("check the balance "+ bc.checkbalance());
                    break;
                }
                
                case 4:
                {
                    System.exit(0);
                   
                }
                  }
            
        }
    }
    
    
}