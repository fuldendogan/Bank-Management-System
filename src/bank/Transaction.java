package bank;

public class Transaction {
    private long accountNumber;
    private double amount;
    private TransactionType type;
    private String description;

    public Transaction(long accountNumber, double amount, TransactionType type, String description) {
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.type = type;
        this.description = description;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "account number: " + accountNumber +
                ",amount: " + amount+
                ",type: "+ type+
                ", description: "+ description+ "}";
    }
}
