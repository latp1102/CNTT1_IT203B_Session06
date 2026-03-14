package b2;

public class TicketSupplier implements Runnable {
    private TicketPool roomA;
    private TicketPool roomB;
    private int supplyCount;
    private int interval;
    private int rounds;

    public TicketSupplier(TicketPool roomA, TicketPool roomB, int supplyCount, int interval, int rounds) {
        this.roomA = roomA;
        this.roomB = roomB;
        this.supplyCount = supplyCount;
        this.interval = interval;
        this.rounds = rounds;
    }
    @Override
    public void run() {
        try {
            for (int i = 0; i < rounds; i++) {
                Thread.sleep(interval);
                roomA.addTickets(supplyCount);
                roomB.addTickets(supplyCount);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            BookingCounter.isSupplierActive = false;
        }
    }
    public static void main(String[] args) throws InterruptedException {
        TicketPool roomA = new TicketPool("A", 10);
        TicketPool roomB = new TicketPool("B", 10);
        BookingCounter b1 = new BookingCounter("Quầy 1", roomA, roomB);
        BookingCounter b2 = new BookingCounter("Quầy 2", roomA, roomB);
        TicketSupplier supplier = new TicketSupplier(roomA, roomB, 3, 3000, 2);
        Thread t1 = new Thread(b1);
        Thread t2 = new Thread(b2);
        Thread thread = new Thread(supplier);
        thread.start();
        t1.start();
        t2.start();
        thread.join();
        t1.join();
        t2.join();
        System.out.println("Quầy 1 bán: " + b1.getSoldCount() + "vé");
        System.out.println("Quầy 2 bán: " + b2.getSoldCount() + "vé");
        System.out.println("Phòng A còn lại: " + roomA.remainingTicket());
        System.out.println("Phòng B còn lại: " + roomB.remainingTicket());
    }
}
