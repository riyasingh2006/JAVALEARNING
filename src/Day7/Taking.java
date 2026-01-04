package Day7;
import java.util.Scanner;
//how to run data at run timr/or taking input from ketword
public class Taking {
    public static void main(String[] args){
      //  int num=20;// hard coded value

        
        //to take value from console to run


        Scanner sc=new Scanner(System.in); // creating scanner obj
        System.out.println("enter a number::");
        int num= sc.nextInt();


        // call method
        System.out.println(num);
    }
}
