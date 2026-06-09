class St1{
    String Name;
    int rollno ;
    void display(){
    System.out.println("Name is sahil and rollno 37");
    }
}

 class Oop {
    public static void main(String[] args){
     St1 obj  = new St1(); //this is basically creation of objects ,or I can say creation of instance.
        obj.Name = "Sahil ";
        obj.rollno = 25037;
        obj.display();

    }
}
