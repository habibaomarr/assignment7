package assignment7q2;
import java.util.Scanner;
public class Assignment7q2 {
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        System.out.print("Enter the number of employees: ");
	        int count = input.nextInt();
	        Employee[] employees = new Employee[count];
	        for (int i = 0; i < count; i++) {
	            System.out.println("Enter details for Employee " + (i + 1) + ":");
	            input.nextLine();
	            System.out.print("Name: ");
	            String name = input.nextLine();
	            System.out.print("id: ");
	            int id = input.nextInt();
	            System.out.print("Salary: ");
	            double salary = input.nextDouble();
	            employees[i] = new Employee(name, id, salary);
	        }
	        if (count > 0) {
	            System.out.print("\nEnter percentage increase for Employee 1 (" + employees[0].getEmployeeName() + "): ");
	            double percent = input.nextDouble();
	            employees[0].increaseSalary(percent);
	        }
	        System.out.println("All Employees Summary ");
	        for (int i = 0; i < employees.length; i++) {
	            Employee emp = employees[i];
	            System.out.println("Employee " + (i + 1) + ":");
	            System.out.println("  id: " + emp.getEmployeeID());
	            System.out.println("  Name: " + emp.getEmployeeName());
	            System.out.println("  Salary: " + emp.getSalary());
	            System.out.println("  Salary greater than 10000? " + emp.isHighSalary());
	        }
	    }
	}
