import java.util.*;
public class ArrayMethod {
    public static void main(String[] args) {
        int[] arr = {2, -1, 3, 4 ,8, 1};
        System.out.println(Arrays.toString(arr));
        // System.out.println(arr[0]);

        // arr[4]= 6;
        // System.out.println(arr[4]);

        // System.out.println(arr.length);

        // Arrays.sort(arr);
        // for (int n: arr) {
        //     System.out.println(n);
        // }

        // System.out.println(Arrays.binarySearch(arr, 3));

        int[] arr1 = Arrays.copyOf(arr, arr.length);
        // System.out.println(Arrays.toString(arr1));

        // Arrays.fill(arr, 2,5,0);
        // System.out.println(Arrays.toString(arr));

        boolean areEqual = Arrays.equals(arr, arr1);
        System.out.println(areEqual);
    }
}
