package b6;

import java.util.LinkedList;
import java.util.Queue;

public class CinemaRoom {

    private String name;
    private Queue<Ticket> tickets = new LinkedList<>();
    private int sold = 0;

    public CinemaRoom(String name, int ticketCount) {
        this.name = name;

        for (int i = 1; i <= ticketCount; i++) {
            tickets.add(new Ticket(name + "-" + i));
        }
    }

    public synchronized Ticket sellTicket() {
        if (tickets.isEmpty()) {
            return null;
        }
        Ticket t = tickets.poll();
        t.setSold(true);
        sold++;
        return t;
    }

    public synchronized void addTickets(int count) {
        int start = tickets.size() + sold + 1;
        for (int i = 0; i < count; i++) {
            tickets.add(new Ticket(name + "-" + (start + i)));
        }
    }

    public String getName() {
        return name;
    }

    public int getSold() {
        return sold;
    }

    public int getRemaining() {
        return tickets.size();
    }
}
