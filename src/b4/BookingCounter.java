package b4;

public class BookingCounter implements Runnable {

    private String name;
    private TicketPool roomA;
    private TicketPool roomB;
    private boolean lockAFirst;

    public BookingCounter(String name, TicketPool roomA, TicketPool roomB, boolean lockAFirst) {
        this.name = name;
        this.roomA = roomA;
        this.roomB = roomB;
        this.lockAFirst = lockAFirst;
    }

    public void sellCombo() {

        if (roomA.isSoldOut() || roomB.isSoldOut()) {
            System.out.println(name + ": Hết vé, bán combo thất bại");
            return;
        }
        if (lockAFirst) {
            synchronized (roomA) {
                System.out.println(name + " đã khóa phòng A");
                synchronized (roomB) {
                    Ticket a = roomA.getAvailable();
                    Ticket b = roomB.getAvailable();
                    if (a != null && b != null) {
                        System.out.println(name + " bán combo: " + a.getTicketId() + " & " + b.getTicketId());
                    } else {
                        if (a != null) roomA.returnTicket(a);
                        if (b != null) roomB.returnTicket(b);
                        System.out.println(name + " bán combo thất bại");
                    }
                }
            }
        } else {
            synchronized (roomB) {
                System.out.println(name + "đã khóa phòng B");
                synchronized (roomA) {
                    Ticket a = roomA.getAvailable();
                    Ticket b = roomB.getAvailable();
                    if (a != null && b != null) {
                        System.out.println(name + " bán combo: " + a.getTicketId() + " & " + b.getTicketId());
                    } else {
                        if (a != null){
                            roomA.returnTicket(a);
                        }
                        if (b != null){
                            roomB.returnTicket(b);
                        }
                        System.out.println(name + " bán combo thất bại");
                    }
                }
            }
        }
    }
    @Override
    public void run() {
        while (true) {
            sellCombo();
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    public static void main(String[] args) {
        TicketPool roomA = new TicketPool("A", 3);
        TicketPool roomB = new TicketPool("B", 3);
        BookingCounter c1 = new BookingCounter("Quầy 1", roomA, roomB, true);
        BookingCounter c2 = new BookingCounter("Quầy 2", roomA, roomB, false);
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        t1.start();
        t2.start();
    }
}