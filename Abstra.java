abstract class Animal{
    abstract void sound();
        public void sleep(){
            System.out.println("The Animal is sleep");
        }
    }

class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}   
class Cat extends Animal{
    void sound(){
        System.out.println("Cat Meoww");
    }
}

public class Abstra {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        d.sleep();
        c.sound();
        c.sleep();
        
    }
}
