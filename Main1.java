interface Vehicle {
    void start();
    void stop();
}
  class Car implements Vehicle{
    public void start (){
        System.out.println("The Car Starts");
    }
public void stop (){
        System.out.println("The Car Stops");
    }
}
class Bike implements Vehicle{
    public void start (){
        System.out.println("The Bike Starts");
    }
public void stop (){
        System.out.println("The Bike Stops");
    }
}
public class Main1{
    public static void main(String[] args) {
        Car c =  new Car();
        Bike b = new Bike();
        c.start();
        c.stop();
        b.start();
        b.stop();
    }
}

