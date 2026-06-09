
import java.io.FileInputStream;;
class Main2{
    public static void main(String[]args){
        int age = 18;
        try{
            if(age<18){
               throw new ArithmeticException("Not valid");
            }
            System.out.println("Eligible");
        }
        catch(ArithmeticException e){
           System.out.println("Exception caught "+e.getMessage());  
        }
       finally{
           System.out.println("Process Completed");
       } 
    }
}