
package Encapsulation;


public class Person {
  private String name;
  private int age;
  private String country;
  
  public void setName(String name){
      this.name = name;
  }
  public String getName(){
      return name;
  }
  
  public void setAge(int age){
      this.age = age;
  }
  public int getAge(){
      return age;
  }
  public void setCountry(String country){
     this.country = country;
  }
  public String getCountry(){
      return country;
  }
  
   public static void main(String[] args){
        Person p1 = new Person();
        p1.setName("joy");
        p1.setAge(24);
        p1.setCountry("Bangladesh");
        
        System.out.println(p1.getName());
        System.out.println(p1.getAge());
        System.out.println(p1.getCountry());
        
    }
}
