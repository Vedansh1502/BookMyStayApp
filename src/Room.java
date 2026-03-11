/**
 * Abstract class representing a general hotel room.
 * This class defines common properties shared by all room types.
 *
 * @author Vedansh
 * @version 2.0
 */

public abstract class Room {

    protected String roomType;
    protected int numberOfBeds;
    protected int roomSize;
    protected double pricePerNight;

    public Room(String roomType, int numberOfBeds, int roomSize, double pricePerNight) {
        this.roomType = roomType;
        this.numberOfBeds = numberOfBeds;
        this.roomSize = roomSize;
        this.pricePerNight = pricePerNight;
    }

    public void displayRoomDetails() {
        System.out.println("Room Type      : " + roomType);
        System.out.println("Beds           : " + numberOfBeds);
        System.out.println("Room Size (sqft): " + roomSize);
        System.out.println("Price per night: $" + pricePerNight);
    }
}