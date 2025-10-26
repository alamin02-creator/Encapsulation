
package Encapsulation;

public class Employee {
    private int employee_id;
    private String employee_name;
    private double employee_salary;

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id; 
    }

    public String getEmployee_name() {
        return employee_name;
    }

    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }

    public double getEmployee_salary() {
        return employee_salary;
    }

    public void setEmployee_salary(double employee_salary) {
        this.employee_salary = employee_salary;
    }
    
    public String getFormattedSalary() {
       return String.format("$%.2f", employee_salary);
    }
    
    public static void main(String[] args){
        Employee employee = new Employee();
        employee.setEmployee_id(05101174);
        employee.setEmployee_name("Aminul islam");
        employee.setEmployee_salary(49400.00);
        
        System.out.println("Employee ID: "+employee.getEmployee_id());
        System.out.println("Employee Name: "+employee.getEmployee_name());
        System.out.println("Employee Salary: "+employee.getEmployee_salary());
        
    }
}
