abstract class Shape{
    abstract void area();
    
        }
        class Circle extends Shape{
            void area(){
                System.out.println("Area of Cricle is pi*r*r ");
            }
        }
        class Square extends Shape{
            void area(){
                System.out.println("Area of sq is a*a");
            }
        }

public class Main {
    public static void main(String[] args) {
        Square s = new Square();
        Circle c = new Circle();
        s.area();
        c.area();
        
    }
}
class Solution {
    public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here
      ArrayList<Integer>dup=new ArrayList<>();
      
        Arrays.sort(arr);
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                dup.add(arr[i]);
            }
        }
        return dup;
    }
}
