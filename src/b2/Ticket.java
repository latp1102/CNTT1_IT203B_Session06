package b2;

public class Ticket {
    private String ticked;
    private String roomName;
    private boolean isSold;

    public Ticket(String ticked, String roomName, boolean isSold) {
        this.ticked = ticked;
        this.roomName = roomName;
        this.isSold = isSold;
    }

    public String getTicked() {
        return ticked;
    }

    public void setTicked(String ticked) {
        this.ticked = ticked;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public boolean isSold() {
        return isSold;
    }

    public void setSold(boolean sold) {
        isSold = sold;
    }
}

