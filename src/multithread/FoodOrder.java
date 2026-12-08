package multithread;

class Food {

    boolean ready = false;

    synchronized void getFood() {

        try {

            while (!ready) {

                System.out.println("Customer is waiting for food...");

                wait();
            }

            System.out.println("Customer received the food!");

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void prepareFood() {

        System.out.println("Chef is preparing food...");

        ready = true;

        System.out.println("Chef prepared the food!");

        notify();
    }
}

public class FoodOrder {

    public static void main(String[] args) throws Exception {

        Food food = new Food();

        Thread customer = new Thread(() -> food.getFood());

        Thread chef = new Thread(() -> food.prepareFood());

        customer.start();

        Thread.sleep(1000);

        chef.start();
    }
}
