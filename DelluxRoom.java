public class DelluxRoom extends Room {
    public DelluxRoom(int roomNumber) {
        super(roomNumber, "Deluxe");
    }

    @Override
    public double calculatebill(int nights) {
        return nights * 2000;
    }
}