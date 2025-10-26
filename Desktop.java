
package Encapsulation;


public class Desktop {
    private String brand;
    private String processor;
    private int ramSize; 

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        this.ramSize = ramSize;
    }

    public void upgradeRam(int additionalRam) {
        if (additionalRam > 0) {
            ramSize += additionalRam;
            System.out.println("RAM upgraded by " + additionalRam + " GB.");
        } else {
            System.out.println("Invalid RAM upgrade value.");
        }
    }

    public static void main(String[] args) {
        Desktop myDesktop = new Desktop();
        myDesktop.setBrand("Lenevo");
        myDesktop.setProcessor("Intel Core i7");
        myDesktop.setRamSize(8);

        System.out.println("---Before upgrade---");
        System.out.println("Brand Name: " + myDesktop.getBrand());
        System.out.println("Processor Name: " + myDesktop.getProcessor());
        System.out.println("RAM Size: " + myDesktop.getRamSize() + " GB");

        myDesktop.upgradeRam(8);

        System.out.println("---After upgrade---");
        System.out.println("RAM: " + myDesktop.getRamSize() + " GB");
    }

}
