package b1;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets;

    public String getRoomName() {
        return roomName;
    }

    public TicketPool(String roomName, int quantity) {
        this.roomName = roomName;
        tickets = new ArrayList<>();
        for (int i = 1; i <= quantity; i++) {
            String id = roomName + "-" + String.format("%03d", i);
            tickets.add(new Ticket(id, roomName, false));
        }
    }

    public synchronized Ticket sellTicket() {
        for (Ticket ticket : tickets) {
            if (!ticket.isSold()) {
                ticket.setSold(true);
                return ticket;
            }
        }
        return null;
    }

    public synchronized int remainingTicket() {
        int count = 0;
        for (Ticket ticket : tickets) {
            if (!ticket.isSold()) {
                count++;
            }
        }
        return count;
    }

    public boolean isSoldOut() {
        return remainingTicket() == 0;
    }
    // b2
    public synchronized void addTickets(int count){
        int curr = tickets.size();
        for (int i = 1; i <= count ;i++) {
            String id = roomName + "-" + String.format("%03d", curr+i);
            tickets.add(new Ticket(id, roomName,false));
        }
        System.out.println("Hệ thống:đã thêm" + count+ "vé mới vào phòng");
    }
}

