package javadsa;
import java.util.HashMap;
import java.util.Map;

public class Hash {
	public static void main(String[] args) {
		int []nums = {1, 2, 3, 2, 4, 1, 5};
		Map<Integer, Integer> map = new HashMap<>();
		for (int num : nums) {
			if (map.containsKey(num)) {
				map.put(num, map.get(num)+1);
			}
			else {
				map.put(num, 1);
			}
		}
		
		System.out.println(map);
	}
	

}
