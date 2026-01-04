package Day7;
import java.util.Arrays;
public class SortingStrings {
    public static void main(String[] args){
        // String s[]={"A","D","C","B" };//checking it will be in sorted order or not
        String s[]={"scoott","marry","join"};
        System.out.println("before sorting"+Arrays.toString(s));
        Arrays.sort(s);
        System.out.println("After sorting"+Arrays.toString(s));

    }

}