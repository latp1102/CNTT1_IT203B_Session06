package b5;

import java.util.Arrays;
import java.util.List;

public class TimeoutManager implements Runnable {

    private List<TicketPool> pools;

    public TimeoutManager(List<TicketPool> pools) {
        this.pools = pools;
    }

    @Override
    public void run() {
        while (true) {
            for (TicketPool p : pools) {
                p.releaseExpiredTickets();
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        TicketPool roomA = new TicketPool("A", 5);
        TicketPool roomB = new TicketPool("B", 5);
        TicketPool roomC = new TicketPool("C", 5);

        List<TicketPool> pools = Arrays.asList(roomA, roomB, roomC);
        for (int i = 1; i <= 5; i++) {
            BookingCounter counter = new BookingCounter("Quầy " + i, pools);
            new Thread(counter).start();
        }
        TimeoutManager manager = new TimeoutManager(pools);
        new Thread(manager).start();
    }
}