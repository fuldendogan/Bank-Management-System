package bank;

public class SavingsAccount extends Account {
    public SavingsAccount(long accountNumber, Customer owner) {
        super(accountNumber, owner);
    }

    @Override
    public void printAccountType() {
        System.out.println("This is a Savings Account");
    }
}
