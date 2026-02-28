package bank;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private long accountNumber;
    private double balance;
    private Customer owner;
    private List<Transaction> transactions;

    public Account(long accountNumber,Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public long getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("You can't deposit negative amount");
            return;
        }
        this.balance += amount;
        Transaction transaction = new Transaction(
                this.accountNumber,
                amount,
                TransactionType.DEPOSIT,
                "Deposit"
        );
        this.transactions.add(transaction);
    }

    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("You can't withdraw negative amount");
            return;
        }
        if(amount > this.balance) {
            System.out.println("You can't withdraw more than balance");
            return;
        }
        this.balance -= amount;
        Transaction transaction = new Transaction(
                this.accountNumber,
                amount,
                TransactionType.WITHDRAW,
                "Withdraw"
        );
        this.transactions.add(transaction);
    }

    public abstract void printAccountType();

    @Override
    public String toString() {
        return "Account{" +
                "account number: " +accountNumber+
                ", balance: " + balance+
                ",owner: " + owner+
                "}";
    }
}
