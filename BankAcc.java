public class BankAcc {
    public static void main(String[] args) {

    }

}

class BankAccount{
    String name;

    int Ac;
    double balance;
    String  pan;
    public void checkBalance(){
        System.out.println("Your current balance is: " + this.balance);
    }
    public void withdraw(int debitedAmount){
        this.balance -= debitedAmount;

    }
    public void deposit(int creditedAmount) {
        this.balance += creditedAmount;
    }

}
