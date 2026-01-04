public class Day3 {
//1. arthimetic operator
    // 2.logical operator && || ! , always return true/false value
    //use only for boolean type data
    public void operator() {
        boolean x = true;
        boolean y = false;
        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!y);
        System.out.println("another variables");
        boolean b1 = 10>20;
        System.out.println(b1);

        boolean b2 = 20> 10;
        System.out.println(b2);

        System.out.println(b1 && b2);
        System.out.println((10<20) && (20>10)); //true


    }
    //3.increment and decrement ++,--
    void IncrementOperator(){
      /*  int a=10;
        System.out.println(a);  //a=10
        a++; //a=a+1; re-assignment the same variable
        System.out.println(a); //a=11

        ++a;
        System.out.println(a); //a=12*/

     /*   //case 2, so in this is a store value in res , which is 10, and then increment value of a, so sout is 10
        int a=10;
        int res = a++;
        System.out.println(post-increment);//post increment ,[print then increment]
        System.out.println(res); //10
        System.out.println(a); // 11, valuse print after incremented
       */


        int a=10;
        int set=++a;
        System.out.println("pre-incremnet");
        System.out.println(set); //11
        System.out.println(a); //11
    }
    void Decrement(){
       /* int b=10;
        --b;
        System.out.println("decrement");
        System.out.println(b); // 9

        */
        System.out.println("post-decrement");
        int b=100;
        int res=b--;
        System.out.println(res); //100
        System.out.println(b); //99

        System.out.println("pre-decrement");
        int set =--b; // here b=99
        System.out.println(set); //98 decrement and store value
        System.out.println(b); //98 print value
    }
}
