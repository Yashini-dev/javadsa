package javadsa;

public class pivot {
	    public static void main(String[] args) {
	        int[] arr = {1, 7, 3, 6, 5, 6};
	        for (int i = 0; i < arr.length; i++) {
	            int leftSum = 0;
	            int rightSum = 0;
	            for (int j = 0; j < i; j++) {
	                leftSum = leftSum + arr[j];
	            }
	            for (int k = i + 1; k < arr.length; k++) {
	                rightSum = rightSum + arr[k];
	            }
	            if (leftSum == rightSum) {
	                System.out.println("Pivot Index: " + i);
	                break;
	            }
	        }
	    }
	}

