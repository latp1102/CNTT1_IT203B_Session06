package b3;
public class BookingCounter extends Thread {
    private TicketPool pool;
    private String room;
    private String name;

    public BookingCounter(TicketPool pool, String room, String name) {
        this.pool = pool;
        this.room = room;
        this.name = name;
    }

    @Override
    public void run(){
        while (true){
            pool.sellTicket(room, name);
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
