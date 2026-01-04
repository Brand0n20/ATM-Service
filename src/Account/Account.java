package Account;

public class Account {
    private String accountNumber;
    private double balance;

    public void withdraw (double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
    }

    public void add_to_balance (double amount) {
        balance += amount;
    }

    public  String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
}
