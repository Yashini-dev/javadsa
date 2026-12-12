package javadsa;
import java.util.*;
public class sorting {
    public static void main(String[] args) {
        Integer[] arr = {50, 40, 65, 87, 78};
        Arrays.sort(arr, Collections.reverseOrder());
        System.out.println(Arrays.toString(arr));
    }
}