package b6;

import java.util.Random;

public class BookingCounter implements Runnable {

    private String name;
    private TicketPool pool;
    private boolean running = true;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        Random random = new Random();
        while (running) {
            Ticket t = pool.sellRandomTicket();
            if (t != null) {
                System.out.println(name + " bán vé " + t.getId());
            } else {
                System.out.println(name + " hết vé.");
            }
            try {
                Thread.sleep(1000 + random.nextInt(2000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}