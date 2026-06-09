class Student1{
    //Default Construtor
    Student1(){
        this(25037);
        System.out.println("Default");
    }
    
    Student1(int x){
        System.out.println(x);
    }
   
}

public class Constructor2 {
        public static void main(String args[]){
            Student1 s = new Student1();
            
          
        }
    }
