package javadsa;

public class ijkarray {
    public static void main(String[] args) {
        int[] arr = {100, 200, 300};
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    int sum = arr[i] + arr[j] + arr[k];
                    if (sum > max) {
                        max = sum;
                    }
                }
            }
        }
        System.out.println("Maximum Sum: " + max);
    }
}

