abstract class Bankaccount{
    private String accountholder;
    private double balance;


public double getBalance(){
    return  balance;
}
public void setBalance(double balance){
    this.balance = balance;
}
public String getAccountholder(){
    return accountholder;
}
public void setAccountholder(String accountholder){
    this.accountholder=accountholder;
}

// CONSTRUCTOR
public Bankaccount(String accountholder, double balance){
    this.accountholder=accountholder;
    this.balance=balance;
}
public void deposit(double amount){
    if(amount>0){
        this.balance += amount;
    }
}
public void withdraw(double amount,double balance){
    if(amount <= balance){
        this.balance -= amount;
    }
    else{
        System.out.println("INSUFFIENT FUNDS....");
    }
}
    abstract public void withdraw1(double amount);
}




class savingaccounts extends Bankaccount{
    public savingaccounts(String accountholder,double balance){
        super(accountholder , balance);
    }
    @Override
    public void withdraw1(double amount){
        if(amount <= getBalance())
        {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw successfull..");
        }
        else{
            System.out.println("Insufficient Funds..");
        }
    }
}



public class BankProject {
    public static void main(String[] args) {
    // Bankaccount bankaccount = new Bankaccount("POOJA", 100000);
    Bankaccount bankaccount = new savingaccounts("Pooja",200000);
    System.out.println("saving account");
    System.out.println(bankaccount.getAccountholder());
    System.out.println(bankaccount.getBalance());
    bankaccount.deposit(20020);
    bankaccount.withdraw1(2000);
    System.out.println(bankaccount.getBalance());
    
    }
}
