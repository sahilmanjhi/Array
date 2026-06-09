class Shape{
    String color = "RED";
}
class Circle extends Shape {
    String color = "BLUE";
    void display (){
        System.out.println(color +","+ super.color);
    }
}
 class Square extends Shape{
    void display(){
    System.out.println(super.color) ;
    }
 }
public class Exmp1 {
    public static void main(String[] args) {
        Circle c= new Circle();
        c. display();
        Square s = new Square();
        s.display();
        
    }
}
