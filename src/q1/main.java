
package q1;

class Vehicle{
    void cost(){
        System.out.println("Diffrent vehicel different cost");
    }
}

class Bus extends Vehicle{
    void display(){
        System.out.println("This is a bus");
    }
}

class Train extends Vehicle{
    void display(){
        System.out.println("This is a train");
    }
}

public class main {
    public static void main(String[] args) {
        Bus b=new Bus();
        b.display();
        b.cost();
        
        Train t=new Train();
        t.display();
        t.cost();
    }
    
}
