package week7;



public class main
{
   
    public static void main(String[] args) {

        
        BankAccount acc1 = new BankAccount(101, "Ram", 5000); //objects
        BankAccount acc2 = new BankAccount(102, "Sam", 3000);

       
        acc1.deposit(2000); //operations of first account
        acc1.withdraw(1500);

        
        acc2.deposit(1000); //opeartions on second account
        acc2.withdraw(500);

        
        System.out.println("Final Account Details:"); //final balance details
        acc1.displayBalance();
        acc2.displayBalance();
    }
}

