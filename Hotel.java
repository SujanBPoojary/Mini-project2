public class Hotel {
    private Room[] rooms;

    public Hotel(Room[] rooms) {
        this.rooms = rooms;
    }

    public Room book(Room room) throws RoomUnavailableException {
        for (Room r : rooms) {
            if (r.getRoomType().equals(room.getRoomType()) && !r.isBooked()) {
                r.setBooked(true);
                return r;
            }
        }
        throw new RoomUnavailableException("No available " + room.getRoomType() + " room.");
    }

    public Room book(Room room, int roomNumber)
            throws RoomUnavailableException, InvalidRoomException {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) {
                if (r.isBooked()) {
                    throw new RoomUnavailableException("Room " + roomNumber + " is already booked.");
                }
                r.setBooked(true);
                return r;
            }
        }
        throw new InvalidRoomException("Room " + roomNumber + " does not exist.");
    }
}