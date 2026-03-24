import java.util.LinkedHashMap;
import java.util.Map;

/**
 * ============================================================
 * MAIN CLASS - BookMyStayApp
 * ============================================================
 *
 * UC1: Application Entry & Welcome Message
 * UC2: Basic Room Types & Static Availability
 * UC3: Centralized Room Inventory Management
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
        System.out.println();
        runUseCase3();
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

    private static void runUseCase3() {
        System.out.println("UC3: Centralized Room Inventory Management");
        System.out.println("------------------------------------------");

        RoomInventory inventory = new RoomInventory();

        // Pseudocode step 1: initialize the inventory in one central place.
        System.out.println("Initial Inventory: " + inventory.getRoomAvailability());

        // Pseudocode step 2: update one room type count in the central map.
        inventory.updateAvailability("DoubleRoom", 4);

        // Pseudocode step 3: read the same map as the single source of truth.
        System.out.println("After Update      : " + inventory.getRoomAvailability());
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

/** UC3 inventory: one central map for room availability counts. */
class RoomInventory {

    /**
     * Stores available room count for each room type.
     * * Key   -> Room type name
     * Value -> Available room count
     */
    private final Map<String, Integer> roomAvailability;

    /**
     * Constructor initializes the inventory
     * with default availability values.
     */
    public RoomInventory() {
        roomAvailability = new LinkedHashMap<String, Integer>();
        initializeInventory();
    }

    /**
     * Initializes room availability data.
     * * This method centralizes inventory setup
     * instead of using scattered variables.
     */
    private void initializeInventory() {
        roomAvailability.put("SingleRoom", 8);
        roomAvailability.put("DoubleRoom", 5);
        roomAvailability.put("SuiteRoom", 2);
    }

    /**
     * Returns the current availability map.
     * * @return map of room type to available count
     */
    public Map<String, Integer> getRoomAvailability() { return roomAvailability; }

    /**
     * Updates availability for a specific room type.
     * * @param roomType the room type to update
     * @param count new availability count
     */
    public void updateAvailability(String roomType, int count) { roomAvailability.put(roomType, count); }
}
