package b6;

public class Supplier implements Runnable {

    private TicketPool pool;

    public Supplier(TicketPool pool) {
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(5000);
                for (CinemaRoom room : pool.getRooms()) {
                    room.addTickets(3);
                    System.out.println("Supplier thêm 3 vé vào phòng " + room.getName());
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
