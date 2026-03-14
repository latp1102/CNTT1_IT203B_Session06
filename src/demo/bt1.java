package demo;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class bt1 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("A", "B", "C");
        Random random = new Random();
        new Thread(() -> {
            while (true){
                String name = list.get(random.nextInt(list.size()));
                System.out.println("Tên: " + name);
                try {
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }).start();
    }
}
