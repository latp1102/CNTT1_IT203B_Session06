package b4;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets;

    public TicketPool(String roomName, int quantity) {
        this.roomName = roomName;
        tickets = new ArrayList<>();
        for (int i = 1; i <= quantity; i++) {
            String id = roomName + "-" + String.format("%03d", i);
            tickets.add(new Ticket(id, roomName));
        }
    }
    public Ticket getAvailable() {
        for (Ticket t : tickets) {
            if (!t.isSold()) {
                t.setSold(true);
                return t;
            }
        }
        return null;
    }
    public void returnTicket(Ticket ticket) {
        ticket.setSold(false);
    }
    public boolean isSoldOut() {
        for (Ticket t : tickets) {
            if (!t.isSold()) {
                return false;
            }
        }
        return true;
    }
}