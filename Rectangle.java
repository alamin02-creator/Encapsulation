
package Encapsulation;


public class Rectangle {
    private double length;
    private double width ;

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
    
    public static void main(String[] args){
        Rectangle R1 = new Rectangle();
        R1.setLength(12.5);
        R1.setWidth(5.7);
        
        System.out.println(R1.getLength());
        System.out.println(R1.getWidth());
        
    }
    
}
