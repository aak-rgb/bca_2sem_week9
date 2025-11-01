
package q5;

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
        System.out.println("balance is "+ this.balance);
        System.out.println();
    }
    
}

class Saving extends Account{
    double min_balance;

    public Saving(double min_balance, String id, String accHolder, String address, double balance) {
        super(id, accHolder, address, balance);
        this.min_balance = min_balance;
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
    
    void display(){
        System.out.println("The minimum balance is: "+ min_balance);
        super.display();
    }
}

class Current extends Account{
    
    double withdrawLimit;

    public Current(double withdrawLimit, String id, String accHolder, String address, double balance) {
        super(id, accHolder, address, balance);
        this.withdrawLimit = withdrawLimit;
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
    
     void display(){
        System.out.println("The maximum withraw limit is: "+ withdrawLimit);
        super.display();
    }
}

public class main {
    
    public static void main(String[] args) {
        Saving s = new Saving(1500,"GN3223", "Aakriit", "Aligarh", 2000);
        s.display();
        
        Current c= new Current(500000,"GN3223", "Aakriit", "Aligarh", 2000); 
        c.display();
        
    }
    
}
