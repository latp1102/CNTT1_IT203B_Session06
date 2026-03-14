package b6;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TicketPool {

    private List<CinemaRoom> rooms = new ArrayList<>();
    private Random random = new Random();

    public void addRoom(CinemaRoom room) {
        rooms.add(room);
    }

    public Ticket sellRandomTicket() {
        if (rooms.isEmpty()) {
            return null;
        }
        CinemaRoom room = rooms.get(random.nextInt(rooms.size()));
        return room.sellTicket();
    }

    public void showStats() {
        System.out.println("\n=== THỐNG KÊ ===");
        for (CinemaRoom room : rooms) {
            System.out.println("Phòng " + room.getName()
                    + ": Đã bán "
                    + room.getSold()
                    + " vé | Còn "
                    + room.getRemaining()
            );
        }
    }
    public List<CinemaRoom> getRooms() {
        return rooms;
    }
}
