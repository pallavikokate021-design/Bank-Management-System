package BankManagement;

import java.util.concurrent.Callable;

public class run {
    public static void main(String[] args) {
        Account a1 =new Account(5000);
        Customer c1 =new Customer("ram",11,a1);
        a1.showBalance();
        a1.deposit(500);

        Account a2 =new Account(10000);
        Customer c2= new Customer("anjali",12,a2);
        a2.showBalance();
    }
}
