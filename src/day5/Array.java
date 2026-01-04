package day5;
/* 1-d array
1. declare an array
2.add values into array
3.find length of an array
4.read single value from an array
5.read multiple values from an array
 */
public class Array {
    public static void main(String[] args) {
        /* approach 1
         int a[]=new int[5]; //declaration
        a[0]=100;
        a[1]=200;
        a[2]=300;
        a[3]=400;
        a[4]=500; */

        // approach 2
        int a[] = {100, 200, 300, 400, 500};
        //lenth of array
        System.out.println(a.length);
        //read single value from an array
        System.out.println(a[3]);
        //reading all th vlaue from array
        //normal for loop
        for (int i = 0; i <= 4; i++) {
            System.out.println(a[i]);
        }
//enhanced for loop
        System.out.println("enhanced loop");
        for (int x : a) {
            System.out.println(x); //so "a" is array its capture new value every time, from array and print as x

        }

        System.out.println("declaring  2-d array");
     /* approach 1
        int a[][]=new int[3][2];

        a[0][0]=100;
        a[0][1]=200;

        a[1][0]=300;
        a[1][1]=400;

        a[2][0]=500;
        a[2][1]=600; */

        //aprroach 2:
       int b[][] = {{100, 200}, {300, 400}, {500, 600}};
     //length/size of array
        System.out.println("length of rows=" +b.length);
        // no of column in specify row
        System.out.println("length of column=" +b[0].length);

        System.out.println("read single value from array");
        System.out.println(b[2][1]);

        System.out.println("enhanced for loop");
        for(int []arr:b){
            for(int x:arr){
                System.out.println(x);
            }
        }
    }


}