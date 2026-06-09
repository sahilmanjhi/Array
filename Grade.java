import java.util.*;
public class Grade {
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
  System.out.println("Enter Marks");
  int n=sc.nextInt();

  if (n>90&&n>=70) {
    System.out.println("Grade A");
    
  }
  else if(n<70&&n>=60){
        System.out.println("Grade B");
    }
   else if (n<60&&n>=30) {
    System.out.println("Grade C");
   }
   else
    System.out.println("Grade D");
  sc.close();
}    
}
