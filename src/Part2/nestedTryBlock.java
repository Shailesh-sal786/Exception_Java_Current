package Part2;

public class nestedTryBlock {
    

    public static void main(String[] args){

        try{
            //Here we have nested try block ,inner try block is used to handle more serious or strong exception

            try{
                int[] arr ={2,3,4,5};
                System.out.println(arr[5]);

            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println(e);
            }
            int a=8,b=0,c;
            //c=a/b;

        }
        catch(ArithmeticException f){
            System.out.println(f);

        }
        System.out.println("End of code");
    }



}
