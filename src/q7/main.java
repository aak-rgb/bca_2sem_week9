
package q7;

class Employee{
    String name;
    int salary;
    
    void showDetails(){
        System.out.println("The name of the employee is: "+ this.name);
        System.out.println("The salary of the employee is: "+ this.salary);
    }
}

class Manager extends Employee{
    String department;
    
    void showDetails(){
        super.showDetails();
        System.out.println("Department is: "+ this.department);
    }
}

public class main {

    public static void main(String[] args) {
        Manager m= new Manager();
        m.name="Aakriti";
        m.salary=1200000;
        m.department= "designing";
        m.showDetails();
    }
    
}
