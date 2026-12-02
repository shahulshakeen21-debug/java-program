class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    // 1. rollNo, name
    Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    // 2. rollNo, name, course
    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    // 3. rollNo, name, course, fees
    Student(int rollNo, String name,
            String course, double fees) {

        this(rollNo, name, course, fees,
                name.toLowerCase() + "@college.com");
    }

    // 4. All five
    Student(int rollNo, String name,
            String course, double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    // Copy constructor
    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {
        System.out.println(
                rollNo + " | " +
                        name + " | " +
                        course + " | " +
                        fees + " | " +
                        email);
    }
}

public class StudentTest {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala", "CSE");
        Student s3 = new Student(103, "Cathy", "ECE", 60000);
        Student s4 = new Student(
                104, "David", "IT", 55000,
                "david@gmail.com");

        Student s5 = new Student(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        System.out.println("\nAfter changing original:");

        s4.name = "David Kumar";

        s4.display();
        s5.display();
    }
}