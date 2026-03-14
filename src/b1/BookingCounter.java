package b1;

import java.util.Random;

public class BookingCounter implements Runnable{
    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private int soldCount;

    public BookingCounter(String counterName, TicketPool roomA, TicketPool roomB) {
        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
    }

    public int getSoldCount(){
        return soldCount;
    }

    @Override
    public void run() {
        Random random = new Random();
        while (!roomA.isSoldOut() || !roomB.isSoldOut()){
            Ticket ticket = null;
            if(random.nextBoolean()){
                ticket = roomA.sellTicket();
            }else {
                ticket = roomB.sellTicket();
            }
            if (ticket != null){
                soldCount++;
                System.out.println(counterName + "đã bán vé" + ticket.getTicked());
            }
            try {
                Thread.sleep(200);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println(counterName + "kết thúc bán vé");
    }
    public static void main(String[] args) throws InterruptedException {
        TicketPool roomA = new TicketPool("A", 10);
        TicketPool roomB = new TicketPool("B", 10);
        BookingCounter counter1 = new BookingCounter("Quầy 1", roomA, roomB);
        BookingCounter counter2 = new BookingCounter("Quầy 2", roomA, roomB);
        Thread t1 = new Thread(counter1);
        Thread t2 = new Thread(counter2);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Quầy 1 bán: " + counter1.getSoldCount() + "vé");
        System.out.println("Quầy 2 bán: " + counter2.getSoldCount() + "vé");
        System.out.println("Vé còn lại: " + roomA.remainingTicket());
        System.out.println("Vé còn lại: " + roomB.remainingTicket());
    }
}
