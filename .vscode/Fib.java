public class Fib{
    static int fibonacci(int n) {
        // Base case
        if (n <=1) {
            return n;
        }
        // Recursive call
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args){
        System.out.println(fibonacci(7));
    }
}