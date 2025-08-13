import java.util.Scanner;

/**
 * Represents an ATM machine.
 * Provides a user interface for withdrawing, depositing, and checking balance.
 */
public class ATM {
    // 5. Connect the ATM with the user's bank account
    private BankAccount userAccount;
    private Scanner scanner;

    /**
     * Constructor to create an ATM instance linked to a specific bank account.
     * @param account The user's bank account.
     */
    public ATM(BankAccount account) {
        this.userAccount = account;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Displays the main menu and handles user interaction.
     */
    public void showMenu() {
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- 🏧 Welcome to the ATM ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Please choose an option: ");

            // Basic input validation for menu choice
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear the invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    handleWithdraw();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye! 👋");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    /**
     * Handles the withdrawal process.
     */
    private void handleWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
                return;
            }
            // 3. Implement withdraw method
            if (userAccount.withdraw(amount)) {
                // 7. Display success message
                System.out.printf("✅ Successfully withdrew $%.2f\n", amount);
            } else {
                // 7. Display failure message (insufficient balance)
                System.out.println("❌ Insufficient balance for this withdrawal.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); // Clear the invalid input
        }
        checkBalance();
    }

    /**
     * Handles the deposit process.
     */
    private void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            // 3. Implement deposit method
            if (userAccount.deposit(amount)) {
                // 7. Display success message
                System.out.printf("✅ Successfully deposited $%.2f\n", amount);
            } else {
                // 7. Display failure message (invalid amount)
                System.out.println("❌ Deposit amount must be positive.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); // Clear the invalid input
        }
        checkBalance();
    }

    /**
     * Checks and displays the current account balance.
     */
    private void checkBalance() {
        // 3. Implement checkBalance method
        System.out.printf("Your current balance is: $%.2f\n", userAccount.getBalance());
    }

    public static void main(String[] args) {
        // 4. Create a BankAccount instance with an initial balance of $1000
        BankAccount account = new BankAccount(1000.00);

        // 1. Create an ATM instance and link it to the account
        ATM atm = new ATM(account);

        // 2. Start the ATM user interface
        atm.showMenu();
    }
}