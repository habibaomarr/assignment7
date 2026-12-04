package assignment7q2;
public class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;
    public Employee() {
        this.employeeName = "";
        this.employeeID = 0;
        this.salary = 0.0;
    }
    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }
    public void increaseSalary(double percentage) {
        if (percentage > 0) {
            salary += salary * (percentage / 100.0);
        }
    }
    public boolean isHighSalary() {
        return salary > 10000;
    }
    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}