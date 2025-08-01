import java.util.Scanner;
class Account
{
   private int  balance;
   public Account ()
   {
       this.balance=300000;
   }
  public int getBalance()
   {
      return balance;
   }
   public boolean withdraw(int amount)
   {
      if(amount>0 && balance>=amount )
      {
         balance-=amount;
         return true;
      }else{
         return false;
      }
     
   }
  public boolean deposit(int amount)
   {
      if(amount>0 )
      {
         balance+=amount;
         return true;
      }else{
         return false;
      }
     
   }

}
public class ATM {
   private  Account account;
   private Scanner sc;
   ATM(){
        account=new Account();
        sc=new Scanner(System.in);
   }
    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch(choice){
               case 1: 
                  withdraw();
                  break;
               case 2:
                  deposit();
                  break;
               case 3:
                  getBalance();
                break;
               case 4:
                System.out.println("Thank you for using the ATM!");  
               System.exit(0);
                 break;
               default:
                 System.out.println("You have entered invalid choice");
            }
         } while(choice!=4);
   }
   private void withdraw()
   {
    System.out.println("Enter the amount you want to withdraw") ;
     int input=sc.nextInt();
     if(account.withdraw(amount)){
     System.out.println("Amount"+ input+ "withdraw successfully") ;
      }
      else{
         System.out.println("Your have entered invalid amount!") ; 
      }
      System.out.println("Your current balance is "+account.getBalance()) ;
   }
   private void deposit()
   {
     System.out.println("Enter the amount you want to deposite") ;
     int input=sc.nextInt();
     if(amount.deposit(input)){
     System.out.println("Amount"+ input+ "deposited successfully") ;
     }
     else{
      System.out.println("You have entered the invalid amount") ;
     }
      System.out.println("Your current balance is "+account.getBalance()) ;
   }
   
   public static void main(String args[])
   {
      ATM at=new ATM();
      at.showMenu();
   }
}