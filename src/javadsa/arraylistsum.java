package javadsa;
import java.util.*;
public class arraylistsum {
	    public static void main(String[] args) {
	        ArrayList<Integer> numbers = new ArrayList<>();
	        numbers.add(100);
	        numbers.add(200);
	        numbers.add(300);
	        int sum = 0;
	        for (int i = 0; i < numbers.size(); i++) {
	            sum = sum + numbers.get(i);
	        }
	        System.out.println("Sum: " + sum);
	    }
	}


