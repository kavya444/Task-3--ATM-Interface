import java.util.Scanner;
public class ATM {
    private User currentUser;
    private Scanner sc;
    public ATM(User user) {
        this.currentUser = user;
        this.sc = new Scanner(System.in);
    }
    public void showMenu() {
        int choice;
        do {
            System.out.println("\n==== ATM MENU ====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    showTransactionHistory();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    System.out.println("Thank you for using our ATM!");
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (choice != 5);
    }
    private void showTransactionHistory() {
        System.out.println("\nTransaction History:");
        if (currentUser.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String transaction : currentUser.getTransactionHistory()) {
                System.out.println(transaction);
            }
        }
    }
    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (currentUser.withdraw(amount)) {
            System.out.println("Withdraw successful. New Balance: " + currentUser.getBalance());
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            currentUser.deposit(amount);
            System.out.println("Deposit successful. New Balance: " + currentUser.getBalance());
        } else {
            System.out.println("Enter amount greater than zero.");
        }
    }
    private void transfer() {
        System.out.print("Enter recipient User ID: ");
        String recipientId = sc.next();
        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();
        User recipient = new User(recipientId, "0000", 0);
        if (currentUser.transfer(recipient, amount)) {
            System.out.println("Transfer successful. New Balance: " + currentUser.getBalance());
        } else {
            System.out.println("Transfer failed. Check balance or amount.");
        }
    }
}
