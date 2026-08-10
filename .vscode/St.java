import java.util.*;;
public class St {
    public static void main(String[] args) {
        Stack<String>name = new Stack<>();
        name.push("Sahil");
         name.push("Akshara");
          name.push("Ishant");
           name.push("Abhhi");
        System.out.println(name);
        System.out.println(name.peek());

       name.pop();
       System.out.println(name);
        name.pop();
       System.out.println(name);
        name.pop();
       System.out.println(name);
       
        name.pop();
       System.out.println(name);
       name.push("Lucky");
       System.out.println(name);
    }
}
