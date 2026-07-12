import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();
        BookingManager manager = new BookingManager();

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.displayAvailableRooms();
                    break;

                case 2:

                    System.out.print("Enter Customer Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    if (hotel.bookRoom(roomNo)) {

                        System.out.println("\nPayment Successful!");
                        System.out.println("Room Booked Successfully.");

                        Reservation reservation =
                                new Reservation(name, roomNo);

                        manager.addReservation(reservation);

                    } else {

                        System.out.println("Room is not available.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Room Number to Cancel: ");
                    int cancelRoom = sc.nextInt();

                    if (hotel.cancelRoom(cancelRoom)) {

                        manager.cancelReservation(cancelRoom);

                        System.out.println("Reservation Cancelled Successfully.");

                    } else {

                        System.out.println("Reservation Not Found.");

                    }

                    break;

                case 4:

                    manager.displayReservations();

                    break;

                case 5:

                    System.out.println("Thank you for using Hotel Reservation System.");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 5);

        sc.close();
    }
}