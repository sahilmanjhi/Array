// 1. Method Overloading 
class Printer {

    // Method with integer parameter
    void printDocument(int copies) {
        System.out.println("Printing " + 
copies + " copies");
    }

    // Method with String parameter
    void printDocument(String message) {
        System.out.println("Secret Message: " + message);
    }
}
// 2. Method Overriding 
class Appliance {

    void turnOn() {
        System.out.println("Appliance is turning on");
    }
}

class Toaster extends Appliance {

    @Override
    void turnOn() {//redefines turnon method 
        System.out.println("Heating up bread");
    }
}




    
public class Exmp2 {
    public static void main(String[] args) {

        // Overloading
        Printer p = new Printer();
        p.printDocument(5);
        p.printDocument("I had gone on a date");

        Appliance a = new Appliance();
        a.turnOn();

        Toaster t = new Toaster();
        t.turnOn();
    }
}