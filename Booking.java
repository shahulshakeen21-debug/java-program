class Booking {

    private String guestName;
    private int roomNumber;
    private String[] services;

    Booking(String guestName, int roomNumber,
            String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        // Defensive copy
        this.services = services.clone();
    }

    // Copy constructor
    Booking(Booking b) {
        this.guestName = b.guestName;
        this.roomNumber = b.roomNumber;
        this.services = b.services.clone();
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);

        System.out.print("Services: ");

        for (String s : services) {
            System.out.print(s + " ");
        }

        System.out.println();
    }
}

public class BookingTest {

    public static void main(String[] args) {

        String[] services = {
            "Spa", "Breakfast", "WiFi"
        };

        Booking b1 =
            new Booking("Arun", 101, services);

        System.out.println("Original booking:");
        b1.display();

        // Try to modify original array
        services[0] = "Laundry";

        System.out.println("\nAfter changing original array:");
        b1.display();

        // Try to modify getter result
        String[] copy = b1.getServices();
        copy[0] = "Laundry";

        System.out.println("\nAfter changing getter array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("\nCopied booking:");
        b2.display();
    }
}