class Student {
    String name;
    int rollNo;

    Student(String n, int r) {
        name = n;
        rollNo = r;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

class Faculty {
    String name;
    String subject;
    Faculty(String n, String s) {
        name = n;
        subject = s;
    }

    void display() {
        System.out.println("Faculty Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

public class Pp1 {
    public static void main(String[] args) {

        Student s1 = new Student("Sahil",25037 );
        Faculty f1 = new Faculty("Dr.Vani", "Java Programming");

        s1.display();
        System.out.println();

        f1.display();
    }
}
