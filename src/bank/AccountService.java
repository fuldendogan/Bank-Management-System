package bank;

import java.util.HashMap;
import java.util.Map;

public class AccountService {
    private Map<Long,Account> accounts;
    private Map<Integer,Customer> customers;
    private OperationLogger logger;

    public AccountService(OperationLogger logger) {
        this.accounts = new HashMap<>();
        this.customers = new HashMap<>();
        this.logger = logger;
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getId(), customer);
        logger.log("Added customer " + customer);
    }

    public Customer findCustomerById(int customerId) {
        return customers.get(customerId);
    }

    public Account openCheckingAccount(long accountNumber, int customerId) {
        Customer customer = customers.get(customerId);
        if(customer == null) {
            logger.log("Customer " + customerId + " not found");
            return null;
        }

        Account account = new CheckingAccount(accountNumber, customer);
        accounts.put(accountNumber, account);
        logger.log("Checking account opened" + account);
        return account;
    }

    public Account openSavingAccount(long accountNumber, int customerId) {
        Customer customer = customers.get(customerId);
        if(customer == null) {
            logger.log("Customer " + customerId + " not found");
            return null;
        }

        Account account =new SavingsAccount(accountNumber, customer);
        accounts.put(accountNumber, account);
        logger.log("Saving account opened" + account);
        return account;
    }

    public Account findAccountByNumber(long accountNumber) {
        return accounts.get(accountNumber);
    }

    public void depositToAccount(long accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if(account == null) {
            logger.log("Account " + accountNumber + " not found");
            return;
        }
        account.deposit(amount);
        logger.log("Depositing " + amount + " to account " + accountNumber);
    }

    public void withdrawFromAccount(long accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if(account == null) {
            logger.log("Account " + accountNumber + " not found");
            return;
        }
        double oldBalance = account.getBalance();
        account.withdraw(amount);
        double newBalance = account.getBalance();
        if(newBalance != oldBalance) {
            logger.log("Withdrawing " + amount + " from " + oldBalance + " to " + newBalance + "from account " + accountNumber);
        }
    }

    public void printBalances(Long accountNumber) {
        Account account = accounts.get(accountNumber);
        if(account == null) {
            logger.log("Account " + accountNumber + " not found");
            return;
        }
        account.printAccountType();
        logger.log("Balance of account " + accountNumber + " is " + account.getBalance());
    }

    public void printTransactions(Long accountNumber) {
        Account account = accounts.get(accountNumber);
        if(account == null) {
            logger.log("Account " + accountNumber + " not found");
            return;
        }
        System.out.println("Transactions of account " + accountNumber + ":");
        for(Transaction transaction : account.getTransactions()) {
            logger.log(transaction.toString());
        }
    }


}
