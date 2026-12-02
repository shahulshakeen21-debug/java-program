
class Student {

    // 3 Data Members
    private int age = 20; // Private
    String name = "Arun"; // Default
    public int mark = 90; // Public

    // 3 Methods
    private void showAge() {
        System.out.println("Age: " + age);
    }

    void showName() {
        System.out.println("Name: " + name);
    }

    public void showMark() {
        System.out.println("Mark: " + mark);
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.showAge(); // Private method
        s.showName(); // Default method
        s.showMark(); // Public method
    }
}