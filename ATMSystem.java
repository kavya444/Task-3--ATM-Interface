import java.util.Scanner;
public class ATMSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user1 = new User("user123", "1234", 100000);
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();
        if (id.equals(user1.getUserId()) && pin.equals(user1.getPin())) {
            ATM atm = new ATM(user1);
            atm.showMenu();
        } else {
            System.out.println("Invalid User ID or PIN!");
        }
    }
}

