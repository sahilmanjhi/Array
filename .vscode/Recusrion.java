public class Recusrion{
    static int printNumbers(int n) {
        // Base case
       
        if (n== 0) 
            return 0; 
        
        //recursion call
       return n + printNumbers(n - 1);
    
    }
    public static void main(String[] args) {
        System.out.println("sum of numbers is"+" " +printNumbers(10));
    }
}