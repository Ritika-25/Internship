import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }
}

class Booking {
    String customerName;
    int roomNumber;
    String category;

    Booking(String customerName, int roomNumber, String category) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
    }
}

public class SimpleHotelSystem {
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeRooms();
        System.out.println("=== Welcome to Simple Hotel System ===");

        while (true) {
            System.out.println("\n1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("Thank you for using the Hotel System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void initializeRooms() {
        for (int i = 1; i <= 3; i++) rooms.add(new Room(i, "Standard"));
        for (int i = 4; i <= 6; i++) rooms.add(new Room(i, "Deluxe"));
        for (int i = 7; i <= 9; i++) rooms.add(new Room(i, "Suite"));
    }

    static void viewAvailableRooms() {
        System.out.print("Enter category (Standard/Deluxe/Suite): ");
        String cat = sc.nextLine();

        System.out.println("\nAvailable " + cat + " Rooms:");
        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(cat) && !r.isBooked) {
                System.out.println("Room " + r.roomNumber);
            }
        }
    }

    static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter category (Standard/Deluxe/Suite): ");
        String cat = sc.nextLine();

        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(cat) && !r.isBooked) {
                r.isBooked = true;
                bookings.add(new Booking(name, r.roomNumber, cat));
                System.out.println("Room " + r.roomNumber + " booked successfully for " + name + ".");
                return;
            }
        }
        System.out.println("No available rooms in this category.");
    }

    static void cancelBooking() {
        System.out.print("Enter your name to cancel booking: ");
        String name = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (b.customerName.equalsIgnoreCase(name)) {
                bookings.remove(i);
                for (Room r : rooms) {
                    if (r.roomNumber == b.roomNumber) {
                        r.isBooked = false;
                        break;
                    }
                }
                System.out.println("Booking canceled successfully for " + name + ".");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No booking found for " + name + ".");
        }
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
        } else {
            System.out.println("\nCurrent Bookings:");
            for (Booking b : bookings) {
                System.out.println("Customer: " + b.customerName + " | Room: " + b.roomNumber + " | Category: " + b.category);
            }
        }
    }
}
