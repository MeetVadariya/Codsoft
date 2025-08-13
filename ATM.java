import java.util.Scanner;


public class ATM {

    private BankAccount userAccount;
    private Scanner scanner;

    
    public ATM(BankAccount account) {
        this.userAccount = account;
        this.scanner = new Scanner(System.in);
    }

    
    public void showMenu() {
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- 🏧 Welcome to the ATM ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Please choose an option: ");

            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); 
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

    
    private void handleWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
                return;
            }

            if (userAccount.withdraw(amount)) {
                
                System.out.printf("✅ Successfully withdrew $%.2f\n", amount);
            } else {
                
                System.out.println("❌ Insufficient balance for this withdrawal.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); 
        }
        checkBalance();
    }


    private void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            
            if (userAccount.deposit(amount)) {
                
                System.out.printf("✅ Successfully deposited $%.2f\n", amount);
            } else {
                
                System.out.println("❌ Deposit amount must be positive.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid amount.");
            scanner.next(); 
        }
        checkBalance();
    }


    private void checkBalance() {
        
        System.out.printf("Your current balance is: $%.2f\n", userAccount.getBalance());
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000.00);


        ATM atm = new ATM(account);

        
        atm.showMenu();
    }
}