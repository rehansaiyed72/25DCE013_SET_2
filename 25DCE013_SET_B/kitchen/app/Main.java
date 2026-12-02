package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales daySales = new DaySales();
        Counter[] counters = {
            new DineInCounter(new String[] {"Pizza", "Soup", "Sushi", "Pasta"}, daySales),
            new OnlineCounter(new String[] {"Soup", "Pasta", "Burger", "Pizza"}, daySales)
        };
        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        int rejected = 0;
        System.out.println("---- Day summary ----");
        for (Counter counter : counters) {
            System.out.println(counter.getName() + ": " + counter.getBills() + " bill(s), "
                    + counter.getRejected() + " rejected, Rs. " + counter.getAmount());
            rejected += counter.getRejected();
        }
        System.out.println("Total bills: " + daySales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + daySales.getTotal());
    }
}
