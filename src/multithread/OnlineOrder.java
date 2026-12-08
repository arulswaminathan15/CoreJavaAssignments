package multithread;

class Order extends Thread {

    public void run() {
        System.out.println("Order processing started");

        try {
            System.out.println("Thread is sleeping...");
            Thread.sleep(2000);

            System.out.println("Order processing continued");

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Order completed");
    }
}

public class OnlineOrder {
    public static void main(String[] args) throws Exception {

        Order t = new Order();

        System.out.println("Thread State: " + t.getState());

        t.start();

        System.out.println("Thread State: " + t.getState());

        Thread.sleep(500);

        System.out.println("Thread State: " + t.getState());

        t.join();

        System.out.println("Thread State: " + t.getState());
    }
}