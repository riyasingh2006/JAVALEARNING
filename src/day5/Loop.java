package day5;

public class Loop {

    public static void main(String[] args) {
        //print to 1 to 10 num
          /*  int i=1;  //initialization
            while(i<=10) //condition
            {
                System.out.println("the num is = " + i);
                i++; // inc/dec
            }*/

        // ptint even no 1 to 10...
           /* int i=2;
            while(i<=10){

                    System.out.println(i);
                i+=2;
            }*/
        int i = 1;
        while (i <= 10) {
            if (i % 2 == 0) {
                System.out.println(i + "even");
            } else {
                System.out.println(i + "odd");
            }
            i++;
        }

    }

    //do-while lopp
    public void Dowhile()
    {

    }

}


