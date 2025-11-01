
package q8;

abstract class Appliance{
    
    String brand;
    int power;
    
    abstract void turnOn();
    abstract void turnOff();
    
    void display(){
        System.out.println("The brand name is: "+ this.brand);
        System.out.println("Power is: "+ this.power);
    }
}

class WashingMachine extends Appliance{
    
    @Override
    void turnOn(){
            System.out.println("Washing machine is turned on when we insert it's plug and rotate the switch on it.");
    }
    
    @Override
    void turnOff(){
            System.out.println("Washing machine is turned off when we unplug it.");
    }
    
    void display(){
        super.display();
        turnOn();
        turnOff();
        System.out.println("----------------");
    }
    
}

class Refrigerator extends Appliance{
    
    @Override
    void turnOn(){
            System.out.println("Refrigerator is turned on when we insert it's plug.");
    }
    
    @Override
    void turnOff(){
            System.out.println("Refrigerator is turned off when we unplug it.");
    }
    
    void display(){
        super.display();
        turnOn();
        turnOff();
        System.out.println("----------------");
    }
}

public class main {
    
    public static void main(String[] args) {
        
        WashingMachine wm= new WashingMachine();
        wm.brand="Philips";
        wm.power=750;
        wm.display();
        
        Refrigerator r= new Refrigerator();
        r.brand="LG";
        r.power=1700;
        r.display();
    }
    
}
