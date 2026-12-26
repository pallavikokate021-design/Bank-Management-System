package BankManagement;

public class Account {

        double balance;
        public Account(double balance){
        this.balance=balance;
        }

        public void showBalance(){
            System.out.println(" New Balanced is :"+balance);

        }
        public void deposit(double deposit){
            balance=balance+deposit;
            System.out.println("you deposit value is : "+deposit);
            System.out.println("your total balance is : "+balance);

        }
        public double withdraw(double amount) {

            System.out.println("your amount is before cutting value is:  " + amount);
            if (balance >= amount) {
                balance = balance - amount;

                System.out.println("your  total amount is  cutting value is:  " + amount);
                System.out.println("total balance is :" + balance);
            } else {
                System.out.println("your balance is less ");
            }
            return balance;

        }
    }


