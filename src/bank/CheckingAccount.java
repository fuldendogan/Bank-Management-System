package bank;

public class CheckingAccount extends Account {

    public CheckingAccount(long accountNumber, Customer owner) {
        super(accountNumber, owner);
    }

    @Override
    public void printAccountType() {
        System.out.println("This is a Checking Account");
    }
}
