import java.util.ArrayList;
import java.util.List;
public class User {
    private String userId;
    private String pin;
    private double balance;
    private List<String> transactionHistory;
    public User(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }
    public String getUserId() {
        return userId;
    }
    public String getPin() {
        return pin;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: +" + amount);
    }
    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdrawn: -" + amount);
            return true;
        }
        return false;
    }
    public boolean transfer(User recipient, double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            recipient.balance += amount;
            transactionHistory.add("Transferred: -" + amount + " to " + recipient.getUserId());
            recipient.transactionHistory.add("Received: +" + amount + " from " + this.getUserId());
            return true;
        }
        return false;
    }
    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}
