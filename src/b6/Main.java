package b6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CinemaSystem system = new CinemaSystem();
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Bắt đầu mô phỏng");
            System.out.println("2. Xem thống kê");
            System.out.println("3. Thoát");
            System.out.println("Nhập lư chọn của bạn: ");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.print("Số phòng: ");
                    int rooms = sc.nextInt();
                    System.out.print("Số vé mỗi phòng: ");
                    int tickets = sc.nextInt();
                    System.out.print("Số quầy bán vé: ");
                    int counters = sc.nextInt();
                    system.start(rooms, tickets, counters);
                    break;
                case 2:
                    system.showStats();
                    break;
                case 3:
                    system.stop();
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn ko hợp lệ");
                    break;
            }
        }while (choice != 3);
    }
}