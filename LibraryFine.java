class Book {

    int id;
    String title;
    String author;
    int finePerDay;

    Book(int id, String title) {
        this(id, title, "Unknown");
    }

    Book(int id, String title, String author) {
        this(id, title, author, 5);
    }

    Book(int id, String title,
            String author, int finePerDay) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.finePerDay = finePerDay;
    }

    void display() {
        System.out.println(
                id + " | " +
                        title + " | " +
                        author);
    }
}

class Member {

    int id;
    String name;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void borrow(Book book) {
        System.out.println(
                name + " borrowed " + book.title);
    }

    void borrow(Book book, int days) {
        System.out.println(
                name + " borrowed " +
                        book.title +
                        " for " + days + " days");
    }

    void borrow(Book... books) {

        System.out.println(
                name + " borrowed " +
                        books.length + " books");

        for (Book b : books)
            System.out.println("- " + b.title);
    }

    long calculateFine(int days, Book book) {
        return (long) days * book.finePerDay;
    }

    long calculateFine(long milliseconds,
            Book book) {

        long days = milliseconds
                / (24L * 60 * 60 * 1000);

        return calculateFine((int) days, book);
    }

    long calculateFine(int days,
            boolean premium,
            Book book) {

        long fine = calculateFine(days, book);

        if (premium)
            fine /= 2;

        return fine;
    }
}

public class LibraryFine {

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Basics");

        Book b2 = new Book(
                102,
                "Data Structures",
                "Ravi");

        Book b3 = new Book(
                103,
                "Operating Systems",
                "Kumar",
                10);

        Member m = new Member(1, "Arun");

        b1.display();
        b2.display();
        b3.display();

        m.borrow(b1);

        m.borrow(b2, 10);

        // Varargs
        m.borrow(b1, b2, b3);

        System.out.println(
                "\nFine for 10 days: Rs." +
                        m.calculateFine(10, b3));

        long milliseconds = 5L * 24 * 60 * 60 * 1000;

        System.out.println(
                "Fine for 5 days: Rs." +
                        m.calculateFine(milliseconds, b3));

        System.out.println(
                "Premium fine for 10 days: Rs." +
                        m.calculateFine(10, true, b3));

        /*
         * m.borrow(b1)
         * -> borrow(Book)
         * 
         * m.borrow(b2, 10)
         * -> borrow(Book, int)
         * 
         * m.borrow(b1, b2, b3)
         * -> borrow(Book...)
         * 
         * int can widen to long, so a long-compatible
         * overload can be selected when appropriate.
         */
    }
}