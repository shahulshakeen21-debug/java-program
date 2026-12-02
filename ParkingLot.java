class Vehicle {

    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "CAR");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate,
            String type,
            String ownerName) {

        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }

    void display() {
        System.out.println(
                plate + " | " +
                        type + " | " +
                        ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    private Vehicle vehicle;
    private int extras;

    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }

    long calculateFee(int hours) {
        return calculateFee(hours * 60L);
    }

    long calculateFee(long minutes) {

        long rate = vehicle.type.equals("BIKE") ? 20 : vehicle.type.equals("EV") ? 40 : 50;

        long hours = (minutes + 59) / 60;

        long fee = hours * rate;

        if ((extras & VALET) != 0)
            fee += 50;

        if ((extras & COVERED) != 0)
            fee += 30;

        if ((extras & EV_CHARGING) != 0)
            fee += 100;

        return fee;
    }

    long calculateFee(long entry, long exit) {
        return calculateFee(exit - entry);
    }

    long calculateFee(String discountCode) {

        long fee = calculateFee(120L);

        if (discountCode.equals("SAVE10"))
            fee = (fee * 90 + 50) / 100;

        return fee;
    }
}

public class ParkingLot {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AA1111");

        Vehicle v2 = new Vehicle("TN02BB2222", "BIKE");

        Vehicle v3 = new Vehicle(
                "TN03CC3333",
                "EV",
                "Arun");

        Vehicle v4 = new Vehicle(
                "TN04DD4444",
                "CAR",
                "Bala");

        Vehicle v5 = new Vehicle(v4);

        v1.display();
        v2.display();
        v3.display();
        v4.display();
        v5.display();

        ParkingTicket p1 = new ParkingTicket(v1, 0);

        ParkingTicket p2 = new ParkingTicket(v2, ParkingTicket.COVERED);

        ParkingTicket p3 = new ParkingTicket(
                v3,
                ParkingTicket.EV_CHARGING);

        ParkingTicket p4 = new ParkingTicket(
                v4,
                ParkingTicket.VALET);

        System.out.println("\nFees:");

        System.out.println("Car 2 hours: Rs."
                + p1.calculateFee(2));

        System.out.println("Bike 90 minutes: Rs."
                + p2.calculateFee(90L));

        System.out.println("EV 3 hours: Rs."
                + p3.calculateFee(3));

        System.out.println("Car with discount: Rs."
                + p4.calculateFee("SAVE10"));

        System.out.println("Entry/Exit: Rs."
                + p1.calculateFee(1000L, 1180L));
    }
}