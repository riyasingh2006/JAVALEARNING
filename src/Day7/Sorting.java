package Day7;

import java.util.Arrays;   // Import Arrays class, predefine class under java

public class Sorting {
    public static void main(String[] args) {
        int a[] = {100, 600, 200, 500, 400};

        System.out.println("Before sorting...");
        System.out.println(Arrays.toString(a));

        Arrays.sort(a);  // Perform sorting

        System.out.println("After sorting...");
        System.out.println(Arrays.toString(a));
    }
}