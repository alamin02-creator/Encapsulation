
package Encapsulation;

import static java.lang.Math.PI;


public class Circle {
    private double radius;
    
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    
    public double calculateArea(){
        double area = PI*radius*radius;
        System.out.println("Area: "+area);
        return area;
    }
    public double calculatePerimeter(){
        double perimeter = 2*PI*radius;
        System.out.println("Perimeter: "+perimeter);
        return perimeter;
    }
    
      public static void main(String[] args){
          Circle c1 = new Circle();
          c1.setRadius(10.0);
          
          System.out.println("Radius: "+c1.getRadius());
          c1.calculateArea();
          c1.calculatePerimeter();
            
        }
        
}
