package b5;

import java.util.List;
import java.util.Random;

public class BookingCounter implements Runnable {

    private String name;
    private List<TicketPool> pools;
    private Random random = new Random();

    public BookingCounter(String name, List<TicketPool> pools) {
        this.name = name;
        this.pools = pools;
    }

    @Override
    public void run() {
        while (true) {
            TicketPool pool = pools.get(random.nextInt(pools.size()));
            boolean vip = random.nextBoolean();
            Ticket t = pool.holdTicket(name, vip);
            if (t != null) {
                try {
                    Thread.sleep(3000); // khách suy nghĩ
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                pool.sellHeldTicket(t, name);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}