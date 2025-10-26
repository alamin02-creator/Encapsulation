
package Encapsulation;


public class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public String getAccountNumber() {
        return accountNumber;
    }
     public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
     public void deposit(double amount) {
        if (amount> 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount>0 && amount<= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("you don't have enough money");
        }
    }

    public static void main(String[] args) {
        Account acc = new Account();
        acc.setAccountNumber("Bcc: 123456789");
        acc.setAccountHolder("Md Mamun");
        acc.setBalance(1000.0);

        System.out.println("Account Holder: " +acc.getAccountHolder());
        System.out.println("Account Number: " +acc.getAccountNumber());
        System.out.println("Initial Balance: " +acc.getBalance());

        acc.deposit(5000.0);
        acc.withdraw(2500.0); 

        System.out.println("Final Balance: " + acc.getBalance());
    }

}
