/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package louis.interfacestatement;

/**
 *
 * @author HP
 */
class Account {
    public String generateStatement(){
        return "Base Account Statement";
    }
    public void deposit(double amount){
        balance+=amount;
    }

     String accountNumber;
     double balance;
    public Account(String accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance =balance;
    }
    
}
