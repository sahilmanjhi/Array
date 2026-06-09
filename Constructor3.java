class Student3{
    String name ;
    int roll ;
    Student3(){
        this(25037,"Sahil");
    }

    Student3(int roll,String name){
        this.roll=roll;
        this.name=name;
    }
    void display(){
        System.out.println(roll);
        System.out.println(name);
    }
}

public class Constructor3 {
    public static void main(String args[]){
        Student3 obj1 = new Student3();
        obj1.display();

    }
}
