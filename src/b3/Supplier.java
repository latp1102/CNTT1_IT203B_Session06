package b3;

public class Supplier extends Thread {
    private TicketPool pool;
    public Supplier(TicketPool pool) {
        this.pool = pool;
    }
    @Override
    public void run() {
        try {
            Thread.sleep(5000);
            pool.addTickets("A", 3);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        TicketPool pool = new TicketPool(2,5);
        BookingCounter b1 = new BookingCounter(pool,"A","Quầy");
        BookingCounter b2 = new BookingCounter(pool,"B", "Quầy");

        Supplier supplier = new Supplier(pool);
        b1.start();
        b2.start();
        supplier.start();
    }
}
