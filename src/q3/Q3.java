
package q3;

class Account{
    String id;
    String accHolder;
    String address;
    double balance;
    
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
    
    static double simpleInterest(double p,double t, double r){
        return ((p*r*t)/100.0);
    }
    
    static double compoundInterest(double p, double t, double r){
        return (p * Math.pow((1 + r / 100.0), t) - p);
    }
}

public class Q3 {
    
    public static void main(String[] args) {
        Account a=new Account();
        a.id="Gn3223";
        a.accHolder="Aakriti";
        a.address="Aligarh";
        a.balance=1500;
        
        a.deposit(500);
        a.withdraw(200);
        System.out.println("left amount "+ a.balance);
        
        System.out.println(Account.simpleInterest(a.balance, 1 , 1.5));
        
        System.out.println(Account.compoundInterest(a.balance, 1 , 1.5));
    }
    
}
