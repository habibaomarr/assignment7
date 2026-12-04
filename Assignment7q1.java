package assignment7q1;
import java.util.Scanner;
public class Assignment7q1 {
	
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        System.out.print("Enter the length of the rectangle: ");
	        double length = input.nextDouble();
	        System.out.print("Enter the width of the rectangle: ");
	        double width = input.nextDouble();
	        Rectangle rect = new Rectangle(length, width);
	        double area = rect.calculateArea();
	        boolean square = rect.isSquare();
	        System.out.println(" Rectangle Details ");
	        System.out.println("Length: " + rect.getLength());
	        System.out.println("Width: " + rect.getWidth());
	        System.out.println("Area: " + area);
	        System.out.println("Is it a square? " + square);
	    }
	}