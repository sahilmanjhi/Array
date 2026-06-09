class Animal{
    void eat(){
        System.out.println("animal eats food");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog Braks, Wolf");
    }
}
 class Cat extends Animal{
    void meow(){
        System.out.println("Cat Meowww");
    }
 }
public class Day13 {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.eat();
        d.bark();
        c.eat();
        c.meow();
        
    }
}

