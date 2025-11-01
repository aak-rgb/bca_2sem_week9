
package q2;

class University{
    String name;
    int rank;
}

class Faculty extends University{
    
    String uniName;
    
    void details(){
        System.out.println("The name of the university is "+ uniName);
    }
}

class Department extends Faculty{
    
    String deptName;
    String chairmen;
    
    void details(){
        System.out.println("The name of the department is "+ deptName);
        System.out.println("The name of the chairmen is "+ chairmen);
    }
    
    void display(){
        super.details();
        details();
    }
}
public class main {

    public static void main(String[] args) {
        Department d=new Department();
        d.rank=10;
        System.out.println("the rank of university is: "+d.rank);
        d.display();
    }
    
}
