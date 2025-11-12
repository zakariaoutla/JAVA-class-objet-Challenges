
public class BankAccount {
    long accountNumber;
    double balance;

    public BankAccount(long accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            System.out.println("deposit done");
        }else {
            System.out.println("deposit failed");
        }
    }

    public void withdraw(double amount){
        if(amount<balance && amount>0){
            balance -=amount;
            System.out.println("withdraw done");
        }else {
            System.out.println("withdraw failed");
        }
    }
    public void displayBalance(){
        System.out.println("Your balance is: "+ balance);
    }
}
