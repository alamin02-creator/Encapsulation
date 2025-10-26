
package Encapsulation;


public class Smartphone {
    private String brand;
    private String model;
    private int storageCapacity; 

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getStorageCapacity() {
        return storageCapacity;
    }

    public void setStorageCapacity(int storageCapacity) {
        this.storageCapacity = storageCapacity;
    }

    public void increaseStorage(int additionalStorage) {
        if (additionalStorage > 0) {
            storageCapacity += additionalStorage;
            System.out.println("Storage increased by " + additionalStorage + " GB.");
        } else {
            System.out.println("Invalid storage increase value.");
        }
    }
    public static void main(String[] args) {
        Smartphone phone1 = new Smartphone();
        phone1.setBrand("Samsung");
        phone1.setModel("Galaxy S25");
        phone1.setStorageCapacity(128);

        System.out.println("---Before upgrade---");
        System.out.println("Brand: " + phone1.getBrand());
        System.out.println("Model: " + phone1.getModel());
        System.out.println("Storage: " + phone1.getStorageCapacity() + " GB");

        phone1.increaseStorage(64); // Increase storage by 64 GB

        System.out.println("---After upgrade---");
        System.out.println("Storage: " + phone1.getStorageCapacity() + " GB");
    }

}
