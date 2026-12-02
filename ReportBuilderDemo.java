class Report {

    String title;
    String author;
    int pages;
    String format;
    boolean colour;

    // Approach A: Telescoping constructors

    Report(String title) {
        this(title, "Unknown");
    }

    Report(String title, String author) {
        this(title, author, 1);
    }

    Report(String title, String author, int pages) {
        this(title, author, pages, "PDF");
    }

    Report(String title, String author,
            int pages, String format) {
        this(title, author, pages, format, false);
    }

    Report(String title, String author,
            int pages, String format, boolean colour) {

        this.title = title;
        this.author = author;
        this.pages = pages;
        this.format = format;
        this.colour = colour;
    }

    // Approach B: Static factory methods

    static Report quick(String title) {
        return new Report(title);
    }

    static Report full(String title, String author,
            int pages) {
        return new Report(
                title, author, pages, "PDF", true);
    }

    // Approach C: Builder

    static class Builder {

        private String title;
        private String author = "Unknown";
        private int pages = 1;
        private String format = "PDF";
        private boolean colour = false;

        Builder(String title) {
            this.title = title;
        }

        Builder author(String author) {
            this.author = author;
            return this;
        }

        Builder pages(int pages) {
            this.pages = pages;
            return this;
        }

        Builder format(String format) {
            this.format = format;
            return this;
        }

        Builder colour(boolean colour) {
            this.colour = colour;
            return this;
        }

        Report build() {
            return new Report(
                    title, author, pages,
                    format, colour);
        }
    }

    void display() {
        System.out.println(
                title + " | " +
                        author + " | " +
                        pages + " pages | " +
                        format + " | Colour: " +
                        colour);
    }
}

public class ReportBuilderDemo {

    public static void main(String[] args) {

        Report r1 = new Report(
                "Java", "Arun", 100, "PDF", true);

        Report r2 = Report.full(
                "Java", "Arun", 100);

        Report r3 = new Report.Builder("Java")
                .author("Arun")
                .pages(100)
                .format("PDF")
                .colour(true)
                .build();

        r1.display();
        r2.display();
        r3.display();
    }
}

/*
 * When many optional fields exist,
 * Builder Pattern is usually better.
 * 
 * Reason:
 * - Easier to read
 * - Avoids many constructors
 * - Optional fields can be skipped
 */