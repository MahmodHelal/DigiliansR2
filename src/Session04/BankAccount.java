package Session04;

public class BankAccount {
    String holderName;
    private double balance;
    int rate;
    double max = 10000;
/*    public BankAccount(String holderName , double balance){
        this.holderName = holderName;
        setBalance(balance);
    }
    public BankAccount(String holderName , double balance, int rate){
//       this(holderName, balance);
        this.rate = rate;
        System.out.println("Constructor with name, balance and rate");
    }*/
    public BankAccount() {
    }
    public void deposit(double amount){
    if (amount <= 0 && amount >= max){
        System.out.println("متعملش كدا تاني");
    }else {
        balance+=amount;
    }
    }
    public void withdraw(double amount){
        if (amount <= 0 || amount > balance || amount > max){
            System.out.println("متعملش كدا تاني");
        }else {
        balance -= amount;
        }
    }
    public void setBalance(double balance){
        if (balance <= 0){
            System.out.println("متعملش كدا تاني");
        }else {
            this.balance = balance;
        }
    }
    public double getBalance(){
        return  balance;
    }

    public void showInfo(){
        System.out.println(
        "Holder Name: " + holderName + " Balance: " + balance);
    }
}
