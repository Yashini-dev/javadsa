package javadsa;
import java.util.Scanner;

public class Calculator {
	    int a;
	    int b;
	    Calculator(int x, int y) {
	        a = x;
	        b = y;
	        System.out.println("Constructor Called");
	    }
	    int add() {
	        return a + b;
	    }
	    int subtract() {
	        return a - b;
	    }
	    int multiply() {
	        return a * b;
	    }
	    int divide() {
	        return a / b;
	    }
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter first number:");
	        int num1 = sc.nextInt();
	        System.out.println("Enter second number:");
	        int num2 = sc.nextInt();
	        Calculator c = new Calculator(num1, num2);
	        System.out.println("Addition: " + c.add());
	        System.out.println("Subtraction: " + c.subtract());
	        System.out.println("Multiplication: " + c.multiply());
	        if (num2 != 0) {
	            System.out.println("Division: " + c.divide());
	        } else {
	            System.out.println("Cannot divide by zero");
	        }
	    }
	}

