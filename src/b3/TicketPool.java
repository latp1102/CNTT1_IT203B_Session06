package b3;

public class TicketPool {
    private int ticketA;
    private int ticketB;

    public TicketPool(int ticketA, int ticketB) {
        this.ticketA = ticketA;
        this.ticketB = ticketB;
    }
    public synchronized void sellTicket(String room, String counter){
        try {
            if (room.equals("A")){
                while (ticketA == 0){
                    System.out.println(counter + " hết vé phòng A, đang chờ");
                    wait();
                }
                ticketA--;
                System.out.println(counter + " bán vé A-" + ticketA);            } else if (room.equals("B")) {
                while (ticketB == 0){
                    System.out.println(counter+ " hết vé phòng B, đang chờ");
                    wait();
                }
                ticketB--;
                System.out.println(counter+ " bán vé B-" + ticketB);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
    public synchronized void addTickets(String room, int amount){
        if (room.equals("A")){
            ticketA += amount;
            System.out.println("Nhà cung cấp thêm "  + amount + " vé vào phòng A");
        }else {
            ticketB += amount;
            System.out.println("Nhà cung cấp thêm" + amount + " vé vào phòng B");
        }
        notifyAll();
    }
}
