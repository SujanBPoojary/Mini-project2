public class Room implements Billable
{
    int room;
    String roomtype;
    boolean isbooked;

    Room(int room,String roomtype,boolean isbooked)
    {
        this.room = room;
        this.roomtype = roomtype;
        this.isbooked = false;  
    }
    public double calculatebill(int noofnights)
    {
        return nights * 1000;
    }

}