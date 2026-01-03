package Part2;

public class second {

    public static void main(String[] args){

        String s = "Dolphin";


        try{
            int a= Integer.parseInt(s);
            //if exception occur at any particular point in try block code after that in try block will not run cursor will move to catch block
            //In special case there will be multiple exception in one try block

            System.out.println(s);
            System.out.println("No Exception after that");
        }
        catch(NumberFormatException n){
            System.out.println("String "+s+" Cannnot be converted to Ineteger");

        }
        System.out.println("Done with this part of Exception");






    }
}
