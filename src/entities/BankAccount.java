package entities;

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

    public double withdraw(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        if (amount > balance) throw new IllegalArgumentException("Amount cannot be greater than Balance");
        balance -= amount;
        return amount;
    }

    public void deposit(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        balance += amount;
    }
}
