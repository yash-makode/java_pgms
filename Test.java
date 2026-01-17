import java.util.*;

public class Test {
    public static void main(String[] args) {

        List<Integer> arr = new ArrayList<>();

        int[] arr1 = {12, 34, 45, 67};

        // Add array elements to list
        for (int i = 0; i < arr1.length; i++) {
            arr.add(arr1[i]);
        }

        // Print list elements
        for (int i = 0; i < arr.size(); i++) {
            System.out.println(arr.get(i));
        }
    }
}
