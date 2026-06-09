class Student4 {
    static int roll = 90;

    Integer a1 = 998;
    Integer b1 = 998;

    void display() {

        if(a1.equals(b1)){
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        System.out.println(a1.equals(b1));
    }
}

public class Static {
    public static void main(String args[]) {
       Student4 obj = new Student4();
        obj.display();

    }
}