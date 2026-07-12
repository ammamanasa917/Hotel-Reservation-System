import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;

    public Hotel() {
        rooms = new ArrayList<>();

        // Standard Rooms
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(103, "Standard", 1500));

        // Deluxe Rooms
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(203, "Deluxe", 2500));

        // Suite Rooms
        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));
    }

    // Display available rooms
    public void displayAvailableRooms() {

        System.out.println("\n========= AVAILABLE ROOMS =========");

        boolean found = false;

        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }

        System.out.println("===================================");
    }

    // Book a room
    public boolean bookRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber && room.isAvailable()) {

                room.setAvailable(false);

                return true;
            }
        }

        return false;
    }

    // Cancel booking
    public boolean cancelRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber && !room.isAvailable()) {

                room.setAvailable(true);

                return true;
            }
        }

        return false;
    }

    // Search room by number
    public Room searchRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }

        }

        return null;
    }

    // Display all rooms
    public void displayAllRooms() {

        System.out.println("\n=========== ALL ROOMS ===========");

        for (Room room : rooms) {
            System.out.println(room);
        }

        System.out.println("=================================");
    }
}