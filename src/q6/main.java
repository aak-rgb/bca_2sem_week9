
package q6;

class Shape{
    
    void area(){
        System.out.println("Area of different shapes is different");
    }
    
}

class Rectangle extends Shape{
    
    void area(double length, double breadth){ 
        System.out.println("Area of rectangle is = " + 2*length*breadth);
    }
    
}

class Circle extends Shape{
    
    void area(double radius){
        System.out.println("Area of circle is= "+ Math.PI*radius*radius );
    }
    
}

public class main {

    public static void main(String[] args) {
        
        Shape s= new Shape();
        s.area();
        
        Rectangle r=new Rectangle();
        r.area(5, 2);
        
        Circle c=new Circle();
        c.area(5);
        
    }
    
}
