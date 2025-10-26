
package Encapsulation;


public class Car {
    private String company_name;
    private String model_name;
    private int year;
    private double mileage;

    public String getCompany_name() {
        return company_name;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getModel_name() {
        return model_name;
    }

    public void setModel_name(String model_name) {
        this.model_name = model_name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    
    public double getMileage() {
        return mileage;
    }

    public static void main(String[] args){
        Car car1 = new Car();
        car1.setCompany_name("Bayerische Motoren Werke");
        car1.setModel_name("Bayerische Motoren Werke M4");
        car1.setYear(2014);
        car1.mileage = 9.7;
        
        System.out.println("Company name: "+car1.getCompany_name());
        System.out.println("Model name: "+car1.getModel_name());
        System.out.println("Release Year: "+car1.getYear());
        System.out.println("Mileage : "+car1.getMileage());
        
        
        
    }
    
    
            
}
