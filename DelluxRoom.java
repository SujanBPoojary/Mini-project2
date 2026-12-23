public class DelluxRoom extends Room {
    public DelluxRoom(int roomNumber) {
        super(roomNumber, "Deluxe");
    }

    @Override
    public double calculateBill(int nights) {
        return nights * 2000;
    }
}