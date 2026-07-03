
package louis.interfacestatement;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String CustomerId;
    private List<Account> accounts =new ArrayList<>();

    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    Customer(String CustomerId, String name) {
        this.CustomerId = CustomerId;
        this.name =name;
        
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public double totalWorth() {
        double total = 0;
        for (Account account : accounts) {
            total += account.balance;
        }
        return total;
    }
}
    

