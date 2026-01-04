package Day7;

public class Searching {
    public static void main(String[] args)
    {
        int a[] = {10,20,30,40,50};
        int Search = 30;
        boolean stage = false; // false -> not found

        for(int i = 0; i < a.length; i++)
        {
            if(a[i] == Search)
            {
                System.out.println("element found");
                stage = true; // make statement true and break loop
                break;
            }
        }

        if(stage == false)
        {
            System.out.println("not found element");
        }

        //find repaeting elemnt from array
     //  int a[]={100,200,200,300,400,500};
//            int num=100;
//            int count=0;
//            for(int value:a)
//            {
//                if(value==num)
//                {
//                    count++; //1,2
//                }
//            }
//            System.out.println(count);
    }
}