

package louis.interfacestatement;


    public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
        super(accountNumber, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    public String generateStatement() {
        return "Account Number: " + accountNumber + ", Balance: " + balance;
    }

    public void addInterest() {
        balance += balance * (interestRate / 100);
    }

    public void withdraw(double amount) {
        if (balance - amount < 0) {
            System.out.println("Withdrawal denied: insufficient funds.");
        } else {
            balance -= amount;
        }
    }
}

 class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String generateStatement() {
        return "Account Number: " + accountNumber + ", Balance: " + balance;
    }

    public void withdraw(double amount) {
        if (balance - amount < -overdraftLimit) {
            System.out.println("Withdrawal denied: overdraft limit exceeded.");
        } else {
            balance -= amount;
        }
    }
}
    

