package javadsa;

public class twopointer {
	public static void main (String[]args) {
	int[] arr= {2, 4, 6,8, 10};
	int target = 18;
	int left = 0;
	int right = arr.length - 1;
	 while (left < right) {
		 int sum= arr[right]+ arr[left];
		 if(sum==target) {
			 System.out.print(arr[right] + " " + arr[left]);
			 break;
		 }
		 else if(sum< target) {
			 left++;
		 }
		 else {
			 right--;
		 }
	 }

   }

}