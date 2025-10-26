
package Encapsulation;


public class Book {
    private String title;
    private String author;
    private int price;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    
    public void applyDiscount(double percentage){
        if(percentage >=0 && percentage <=100){
            double discountAmount = price*(percentage/100);
            price -= discountAmount;
            System.out.println("Discount given: "+percentage+"%");
        }
        else{
            System.out.println("Invalid discount percentage");
        }
    }
    public static void main(String[] args){
        Book book1 = new Book();
        book1.setTitle("java programming");
        book1.setAuthor("jahirul islam joy");
        book1.setPrice(550);
        
        System.out.println("---Before Discount---");
        System.out.println("Title: " + book1.getTitle());
        System.out.println("Author: " + book1.getAuthor());
        System.out.println("Price: " + book1.getPrice());

        book1.applyDiscount(25); 

        System.out.println("---After Discount---");
        System.out.println("Price: " + book1.getPrice());

    }
}
