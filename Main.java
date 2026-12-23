import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Hotel hotel = new Hotel(new Room[] {
            new StandardRoom(1),
            new DelluxRoom(2),
            new StandardRoom(3)
        });

        boolean running = true;

        while (running) {
            System.out.println("\n1. Book by room type");
            System.out.println("2. Book by room number");
            System.out.println("3. Exit");
            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1: {
                    String type = readRoomType(input);
                    Room request = createRoom(type);

                    try {
                        Room booked = hotel.book(request);
                        System.out.println("Room " + booked.getRoomNumber() + " (" + booked.getRoomType() + ") booked.");
                        showBill(input, booked);
                    } catch (RoomUnavailableException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Booking process complete");
                    }
                    break;
                }

                case 2: {
                    int number = readInt(input, "Enter room number: ");

                    try {
                        // The room argument is not used when a number is given, so a placeholder is passed
                        Room booked = hotel.book(new StandardRoom(0), number);
                        System.out.println("Room " + booked.getRoomNumber() + " (" + booked.getRoomType() + ") booked.");
                        showBill(input, booked);
                    } catch (RoomUnavailableException | InvalidRoomException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Booking process complete");
                    }
                    break;
                }

                case 3:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }

        input.close();
        System.out.println("Thank you for using the hotel booking system.");
    }

    // Keeps asking until the user types a whole number
    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                input.nextLine();
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // Keeps asking until the user types "standard" or "deluxe"
    private static String readRoomType(Scanner input) {
        while (true) {
            System.out.print("Enter room type (standard/deluxe): ");
            String type = input.nextLine().trim().toLowerCase();
            if (type.equals("standard") || type.equals("deluxe")) {
                return type;
            }
            System.out.println("Unknown room type. Please type standard or deluxe.");
        }
    }

    // Creates a room object of the requested type
    private static Room createRoom(String type) {
        if (type.equals("standard")) {
            return new StandardRoom(0);
        }
        return new DelluxRoom(0);
    }

    // Asks for the number of nights and prints the bill for the booked room
    private static void showBill(Scanner input, Room booked) {
        int nights = readInt(input, "Enter number of nights: ");
        System.out.println("Total bill: " + booked.calculatebill(nights));
    }
}