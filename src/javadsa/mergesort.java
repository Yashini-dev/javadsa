package javadsa;
import java.util.Arrays;
public class mergesort {
    public static void main(String[] args) {
        int[] a = {30, 10, 20};
        int[] b = {60, 40, 50};
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length) {
            c[k++] = a[i++];
        }
        while (j < b.length) {
            c[k++] = b[j++];
        }
        for (i = 0; i < c.length; i++) {
            for (j = i + 1; j < c.length; j++) {
                if (c[i] > c[j]) {
                    int temp = c[i];
                    c[i] = c[j];
                    c[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(c));
    } 
}