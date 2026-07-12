import java.io.*;
import java.util.ArrayList;

public class BookingManager {

    private ArrayList<Reservation> reservations;
    private final String FILE_NAME = "bookings.txt";

    public BookingManager() {
        reservations = new ArrayList<>();
        loadReservations();
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        saveReservations();
    }

    public void cancelReservation(int roomNumber) {
        Reservation found = null;

        for (Reservation r : reservations) {
            if (r.getRoomNumber() == roomNumber) {
                found = r;
                break;
            }
        }

        if (found != null) {
            reservations.remove(found);
            saveReservations();
        }
    }

    public void displayReservations() {

        if (reservations.isEmpty()) {
            System.out.println("\nNo Reservations Found.");
            return;
        }

        System.out.println("\n========= RESERVATIONS =========");

        for (Reservation r : reservations) {
            System.out.println(r);
        }

        System.out.println("===============================");
    }

    private void saveReservations() {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (Reservation r : reservations) {
                writer.println(r.getCustomerName() + "," + r.getRoomNumber());
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving reservations.");

        }
    }

    private void loadReservations() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 2) {

                    String name = data[0];
                    int roomNo = Integer.parseInt(data[1]);

                    reservations.add(new Reservation(name, roomNo));
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading reservations.");

        }
    }
}