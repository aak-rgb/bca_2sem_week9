
package q10;
class Student{
    int rollNo;
    String name;
    int marks;
    static String schoolName;
    
    static void changeSchoolName(String newName){
        schoolName=newName;
    }
    
    void display(){
        System.out.println("Roll number: "+ rollNo);
        System.out.println("Name is: "+ name);
        System.out.println("Marks is: "+ marks);
        System.out.println("School name is: "+ schoolName);
        System.out.println("---------------");
    }
}

public class main {

    public static void main(String[] args) {
        Student s= new Student();
        s.rollNo=570;
        s.name="Aakriti";
        s.marks=75;
        Student.schoolName="amu";
        s.display();
        
        Student.changeSchoolName("ds");
        s.display();
    }
    
}
