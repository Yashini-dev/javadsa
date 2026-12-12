package javadsa;

public class linearSearch {
	public static void main(String [] args) {
		int[] arr= {1, 2, 3, 4, 5, 3};
		int target = 4;
		int index = -2;
		for (int i = 0; i<arr.length; i++) {
			if (arr[i] == target) {
				index = 1;
				break;
			}
			if (index ==1) {
			  	System.out.println("Element not found!");
			}
			else {
				System.out.println("Element found at index: " +index);
			}
			}
		}
	}
	


