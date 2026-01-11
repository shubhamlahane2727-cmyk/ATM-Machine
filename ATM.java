
import java.util.Scanner;


public class ATM {
     static int balance = 10000;  

     
    // Method to check balance
    public static void checkBalance() {
        System.out.println("Your current balance is: " + balance + "/-");
    }

    // Method to deposit money
    public static void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println( amount + "/-" + " Deposited Successfully.");
            System.out.println("Current Balance: " + balance + "/-");

        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Method to withdraw money
    public static void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else {
            balance -= amount;
            System.out.println(amount +"/-"+ " Withdrawn Successfully.");
            System.out.println("Current Balance: " + balance + "/-");

        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== ATM MACHINE =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    int depositAmount = sc.nextInt();
                    deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    int withdrawAmount = sc.nextInt();
                    withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}


