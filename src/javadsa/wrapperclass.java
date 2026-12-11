package javadsa;
import java.util.*;
public class wrapperclass {
	public static void main (String[]args) {
		int [] num = {1,4,5,6,7};
		Set <Integer> set = new HashSet<>();
		for (int n : num) {
			set.add(n);
			System.out.println(set);
			
		}
		
		
	}

}
