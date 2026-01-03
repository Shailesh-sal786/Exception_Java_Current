import java.net.SocketOption;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void Except(){

        System.out.println("Main method is starting");
        int a=5,b=0,c;

        try {
            c = a / b;
            System.out.println(c);


        }
        catch (Exception e){
            System.out.println(e);

        }

        String t = null;
        try{
            System.out.println(t.toUpperCase());

        }
        catch(NullPointerException e){
            System.out.println("t cant be converted to Upper case");

        }

    }
    public static void main(String[] args) {
        Main.Except();
        System.out.println("Main method is starting");
        int a=5,b=0,c;
        try {
            c = a / b;
            System.out.println(c);

        }
        catch (ArithmeticException e){
            System.out.println(e);

        }


    }
}