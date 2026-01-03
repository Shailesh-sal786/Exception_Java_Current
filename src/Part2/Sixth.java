package Part2;

import java.util.stream.IntStream;

public class Sixth {

    public static void main(String[] args){

        int a=6,b=2,c;

        int[] arr = {1,3,4};
        try{
            int t= Integer.parseInt("Kite");

            c=a/b;
            System.out.println(c);
            System.out.println(arr[4]);
        }

        //Here  we can handle multiple exception using only one catch block with the help of "|" seprator ,its not OR operator here
        catch(ArithmeticException | ArrayIndexOutOfBoundsException|NullPointerException|NumberFormatException e){
            System.out.println(e);

        }

        System.out.println("End of code");
    }



}
