package Part2;

public class Seventh {


    public static void main(String[] args){

        int a=6,b=2,c;

        int[] arr = {1,3,4};
        try{
            int t= Integer.parseInt("Kite");


            c=a/b;
            System.out.println(c);
            System.out.println(arr[4]);
        }
//We can have multiple catch block to handle several exception
        catch(ArithmeticException h){
            System.out.println(h);

        }
        catch(NumberFormatException i)
        {
            System.out.println(i);
        }
        catch(NullPointerException j){
            System.out.println(j);
        }



        System.out.println("End of code");
    }



}
