package b2;
import java.util.Random;

public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool roomA, roomB;
    private int soldCount = 0;
    public static volatile boolean isSupplierActive = true;

    public BookingCounter(String name, TicketPool roomA, TicketPool roomB) {
        this.counterName = name;
        this.roomA = roomA;
        this.roomB = roomB;
    }
    @Override
    public void run() {
        Random rd = new Random();
        while (!roomA.isSoldOut() || !roomB.isSoldOut() || isSupplierActive) {
            Ticket t = rd.nextBoolean() ? roomA.sellTicket() : roomB.sellTicket();
            if (t != null) {
                soldCount++;
                System.out.println(counterName + " đã bán vé " + t.getTicked());
                try { Thread.sleep(200);
                } catch (InterruptedException e) {}
            } else {
                if (isSupplierActive) {
                    try { Thread.sleep(500);
                    } catch (InterruptedException e) {}
                } else {
                    break;
                }
            }
        }
        System.out.println(counterName + "kết thúc bán vé");
    }
    public int getSoldCount() { return soldCount; }
}
