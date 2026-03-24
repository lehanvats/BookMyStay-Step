/**
 * ============================================================
 * MAIN CLASS - BookMyStayApp
 * ============================================================
 *
 * UC1: Application Entry & Welcome Message
 * UC2: Basic Room Types & Static Availability
 */
public class BookMyStayApp {

    /**
     * Application entry point.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        runUseCase1();
        System.out.println();
        runUseCase2();
    }

    private static void runUseCase1() {
        System.out.println("========================================");
        System.out.println(" Welcome to BookMyStay Hotel Booking App");
        System.out.println("========================================");
        System.out.println("System started successfully.");
    }

    private static void runUseCase2() {
        System.out.println("UC2: Room Initialization and Static Availability");
        System.out.println("-----------------------------------------------");

        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        singleRoom.displayRoomDetails();
        doubleRoom.displayRoomDetails();
        suiteRoom.displayRoomDetails();

        // Static counts are intentionally simple to illustrate early-stage availability.
        int availableSingleRooms = 8;
        int availableDoubleRooms = 5;
        int availableSuiteRooms = 2;

        System.out.println("\nCurrent Availability:");
        System.out.println("Single Rooms: " + availableSingleRooms);
        System.out.println("Double Rooms: " + availableDoubleRooms);
        System.out.println("Suite Rooms : " + availableSuiteRooms);
    }
}

/**
 * =====================================================================
 * ABSTRACT CLASS - Room
 * =====================================================================
 */
abstract class Room {

    protected int numberOfBeds;
    protected int squareFeet;
    protected double pricePerNight;

    public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
        this.numberOfBeds = numberOfBeds;
        this.squareFeet = squareFeet;
        this.pricePerNight = pricePerNight;
    }

    public void displayRoomDetails() {
        System.out.println("\nRoom Type   : " + getClass().getSimpleName());
        System.out.println("Beds        : " + numberOfBeds);
        System.out.println("Area (sq ft): " + squareFeet);
        System.out.println("Price/Night : Rs." + pricePerNight);
    }
}

/** Represents a single room in the hotel. */
class SingleRoom extends Room {
    public SingleRoom() {
        super(1, 250, 1500.0);
    }
}

/** Represents a double room in the hotel. */
class DoubleRoom extends Room {
    public DoubleRoom() {
        super(2, 400, 2500.0);
    }
}

/** Represents a suite room in the hotel. */
class SuiteRoom extends Room {
    public SuiteRoom() {
        super(3, 750, 5000.0);
    }
}


