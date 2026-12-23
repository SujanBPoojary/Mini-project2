public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel(new Room[] {
            new StandardRoom(1),
            new DelluxRoom(2),
            new StandardRoom(3)
        });

        Room standard = null;
        Room dellux = null;

        try {
            standard = hotel.book(new StandardRoom(0));
            System.out.println("Standard room " + standard.getRoomNumber() + " booked.");

            dellux = hotel.book(new DelluxRoom(0), 2);
            System.out.println("Deluxe room " + dellux.getRoomNumber() + " booked.");

            try {
                hotel.book(new DelluxRoom(0), 2);
            } catch (RoomUnavailableException e) {
                System.out.println("Error: " + e.getMessage());
            }

            try {
                hotel.book(new DelluxRoom(0), 9);
            } catch (InvalidRoomException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Standard room bill: " + standard.calculateBill(2));
            System.out.println("Deluxe room bill: " + dellux.calculateBill(2));

        } catch (RoomUnavailableException | InvalidRoomException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Booking process complete");
        }
    }
}