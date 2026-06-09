 class Vehicle{


void brake (){
    System.out.println("apply brake to stop");
}
Vehicle(){
    System.out.println("construtor");
}
 }
 class car extends Vehicle{
    car (){
     super();
    }
   
    void display(){
       super.brake();
    
    }
 }
 
 
class Inheritance {
public static void main(String[] args) {
    
    car c = new car();
    c.display();
   

}    
}
