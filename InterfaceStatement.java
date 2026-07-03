

package louis.interfacestatement;

/**
 *
 * @author HP
 */
public class InterfaceStatement {
    public static void main(String[] args){
        System.out.println("===BANKING SYSTEM STARTING");
        SavingsAccount savings = new SavingsAccount("SAVINS-10000",100000.0,4.7);
        CurrentAccount current = new CurrentAccount("CURT-20006",300000.0,6.4);
        
        Customer customer = new Customer("CUST-05","NEASTA JAYLEN");
        customer.addAccount(savings);
         customer.addAccount(current);
         
         savings.deposit(50000);
           savings.withdraw(3000);
           savings.withdraw(5000);
         savings.addInterest();
         
           current.withdraw(6000);
           current.withdraw(2000);
        
        
         System.out.println(savings.generateStatement());
          System.out.println(current.generateStatement());
          
         
        System.out.println("Savings withdraw 3000 suceeded");
        System.out.println("Savings withdraw 5000 suceeded");
        System.out.println("Savings withdraw 6000 suceeded");
        System.out.println("Savings withdraw 2000(exceeds overdraft) suceeded");
        
        
    }
    public interface Statement {
    String generateStatement();
}
    


public abstract class Account {
    public String accountNumber;
    public double balance;

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    
}

    
    }

