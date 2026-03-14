package b5;

import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private String roomName;
    private List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int quantity) {
        this.roomName = roomName;
        for (int i = 1; i <= quantity; i++) {
            String id = roomName + "-" + String.format("%03d", i);
            tickets.add(new Ticket(id, roomName));
        }
    }
    public synchronized Ticket holdTicket(String counter, boolean vip) {
        for (Ticket t : tickets) {
            if (!t.isSold() && !t.isHeld()) {
                t.setHeld(true);
                t.setVip(vip);
                t.setHolder(counter);
                long expiry = System.currentTimeMillis() + 5000;
                t.setHoldExpiryTime(expiry);
                System.out.println(counter + ": Đã giữ vé " + t.getTicketId() + (vip ? " (VIP)" : "") + ". Vui lòng thanh toán trong 5s");
                return t;
            }
        }
        return null;
    }
    public synchronized void sellHeldTicket(Ticket t, String counter) {
        if (t != null && t.isHeld() && !t.isSold()) {
            t.setSold(true);
            t.setHeld(false);
            System.out.println(counter + "Thanh toán thành công " + t.getTicketId());
        }
    }
    public synchronized void releaseExpiredTickets() {
        long now = System.currentTimeMillis();
        for (Ticket t : tickets) {
            if (t.isHeld() && !t.isSold() && now > t.getHoldExpiryTime()) {
                t.setHeld(false);
                t.setHolder(null);
                System.out.println("TimeoutManager: Vé "+ t.getTicketId() + " hết hạn giữ, đã trả lại kho");
            }
        }
    }
}