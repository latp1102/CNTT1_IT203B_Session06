package b4;

public class Ticket {

    private String ticketId;
    private String roomName;
    private boolean sold;

    public Ticket(String ticketId, String roomName) {
        this.ticketId = ticketId;
        this.roomName = roomName;
        this.sold = false;
    }
    public String getTicketId() {
        return ticketId;
    }
    public boolean isSold() {
        return sold;
    }
    public void setSold(boolean sold) {
        this.sold = sold;
    }
}