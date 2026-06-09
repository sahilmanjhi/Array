class Student2{
    //Default Construtor
    Student2(){
        this(25037,25045);
        System.out.println("Default");
    }
    
    Student2(int x, int y){
        System.out.println(x);
         System.out.println(y);
    }
   
}

public class Constructor1 {
        public static void main(String args[]){
            Student2 s = new Student2();
        }
    }

