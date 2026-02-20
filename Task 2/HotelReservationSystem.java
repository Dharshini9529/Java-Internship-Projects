import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        // Predefined Rooms
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 4000));
        rooms.add(new Room(103, "Suite", 7000));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    for (Room r : rooms) {
                        if (r.isAvailable()) {
                            System.out.println("Room " + r.getRoomNumber() +
                                    " | " + r.getCategory() +
                                    " | Price: " + r.getPrice());
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter room number to book: ");
                    int roomNo = sc.nextInt();

                    for (Room r : rooms) {
                        if (r.getRoomNumber() == roomNo && r.isAvailable()) {
                            r.bookRoom();
                            bookings.add(new Booking(name, r));
                            System.out.println("Payment Successful!");
                            System.out.println("Room Booked Successfully!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelRoom = sc.nextInt();

                    for (Room r : rooms) {
                        if (r.getRoomNumber() == cancelRoom && !r.isAvailable()) {
                            r.cancelRoom();
                            System.out.println("Booking Cancelled!");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}