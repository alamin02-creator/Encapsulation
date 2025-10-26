
package Encapsulation;


public class BankAccount {
    private String accountNumber;
    private double balance;

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public static void main(String[] args){
        BankAccount ac = new BankAccount();
        ac.setAccountNumber("BAB-24742");
        ac.setBalance(5000);
        
        System.out.println("Bank Account Number: "+ac.getAccountNumber());
        System.out.println("Bank Balance: "+ac.getBalance());
    }
}
