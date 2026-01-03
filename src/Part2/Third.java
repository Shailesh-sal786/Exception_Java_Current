package Part2;

public class Third {



    public static void main(String[] args){

        int a= 6, b=0,c ;
        int d= 6, e=0,f ;
        int g= 6, h=0,i ;
//Observe carefully each case you will gwet all answer


        try{

            System.out.println("Learn Coding");
            c= a/b;
           System.out.println(c);
           System.out.println("like share");

        }
        catch(ArithmeticException l){
            f= d/e;
            System.out.println(f);
            System.out.println("Cant divide by zero");
            System.out.println("ho gya exception handle bhai");

        }
        finally{
            System.out.println("Welcome to finally ");
            i=g/h;
            System.out.println(i);
            System.out.println("Subscribe");

        }
      System.out.println("Done with this part");




    }
}
