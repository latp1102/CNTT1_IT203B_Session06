package b6;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CinemaSystem {

    private TicketPool pool = new TicketPool();
    private ExecutorService executor;
    private List<BookingCounter> counters = new ArrayList<>();

    public void start(int roomCount, int ticketsPerRoom, int counterCount) {
        for (int i = 0; i < roomCount; i++) {
            char name = (char) ('A' + i);
            pool.addRoom(new CinemaRoom(String.valueOf(name), ticketsPerRoom));
        }
        executor = Executors.newCachedThreadPool();
        for (int i = 1; i <= counterCount; i++) {
            BookingCounter counter = new BookingCounter("Quầy " + i, pool);
            counters.add(counter);
            executor.submit(counter);
        }
        executor.submit(new Supplier(pool));
        executor.submit(new DeadlockDetector());
        System.out.println("Hệ thống đã khởi động");
    }

    public void showStats() {
        pool.showStats();
    }

    public void stop() {
        for (BookingCounter c : counters) {
            c.stop();
        }
        executor.shutdownNow();
        System.out.println("Hệ thống đã dừng");
    }
}