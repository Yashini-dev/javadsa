package javadsa;
import java.util.*;
public class hashmap {
	public static void main(String [] args) {
		int[] arr = {2, 4, 6, 8};
		Map<Integer, Integer> map = new HashMap<>();
		for (int num:arr) {
			map.put(num, num);
		}
		System.out.println(map.keySet());
	}

}
