public class BankAccount {
    private double balance;

  
    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0; // Balance cannot be negative
        }
    }

  
    public double getBalance() {
        return this.balance;
    }

 
    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            return true;
        }
        return false;
    }

  
    public boolean withdraw(double amount) {
        
        if (amount > 0 && amount <= this.balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}