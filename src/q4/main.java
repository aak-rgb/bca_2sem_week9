
package q4;

abstract class Account{
    String id;
    String accHolder;
    String address;
    double balance;
    
    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    Account(String id, String accHolder, String address, double balance) {
        this.id = id;
        this.accHolder = accHolder;
        this.address = address;
        this.balance=balance;
    }
    
    void display(){
        System.out.println("id is "+ this.id);
        System.out.println("account holder is "+ this.accHolder);
        System.out.println("address is "+ this.address);
        System.out.println("address is "+ this.balance);
    }
    
}

class Savingacc extends Account{

    public Savingacc(String id, String accHolder, String address, double balance) {
        super(id, accHolder, address, balance);
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println(amount+" is deposited.");
    }
    
    void withdraw(double amount){
        if(amount>balance){
            System.out.println("invalid amount");
        }
        else{
           balance-=amount;
            System.out.println(amount+" is withdrawn.");
        }
    }
}

public class main {
    
    public static void main(String[] args) {
        Savingacc a=new Savingacc("gn3223", "Aakriti", "Aligarh", 1500);
        a.deposit(500);
        a.withdraw(200);
        a.display();
    }
    
}
