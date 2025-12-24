package week7;



public class BankAccount
{
    
    
    int accountNumber;
    String holderName;
    double balance;

   
    BankAccount(int accNum, String name, double bal) { //Constructor
        accountNumber = accNum ;
        holderName = name;
        balance = bal;
    }

    
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " deposited into account " + accountNumber);
    }

    
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " withdrawn from account " + accountNumber);
        } else {
            System.out.println("Insufficient balance in account " + accountNumber);
        }
    }

    
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
        System.out.println("Current Balance: " + balance);
        System.out.println();
    }
}

