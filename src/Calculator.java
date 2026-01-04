public class Calculator {
   //System.out.println("Hello and welcome!");
    public void addition() {
       int a=4,b=5;
       int c= a+b;
        System.out.println("sum of a and b=" +c);

    }
    public int subtraction() {
        int a=14,b=5;
        int c= a-b;
       // System.out.println("sum of a and b=" +c);
        return c;
    }

    public int multiplication() {
        int a = 14, b = 5;
        int c = a * b;
        // System.out.println("sum of a and b=" +c);
        return c;
    }

    public int division(int a, int b) {
        // int c= a/b;
        return a / b;
    }
}
