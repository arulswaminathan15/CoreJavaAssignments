package multithread;

class Store {

    int product = 0;

    synchronized void produce() {

        product++;

        System.out.println("Producer created product: " + product);

        notify();

    }

    synchronized void consume(String name) {

        try {

            while (product == 0) {

                System.out.println(name + " is waiting...");

                wait();
            }

            product--;

            System.out.println(name + " consumed a product");

            if (product == 0) {
                System.out.println("No products available");
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void produceMultiple() {

        product += 3;

        System.out.println("\nProducer created 3 products");

        System.out.println("Total products: " + product);

        notifyAll();
    }
}

public class ProducerConsumer {

    public static void main(String[] args) throws Exception {

        Store store = new Store();

        Thread c1 = new Thread(() -> store.consume("Consumer 1"));

        Thread c2 = new Thread(() -> store.consume("Consumer 2"));

        Thread c3 = new Thread(() -> store.consume("Consumer 3"));

        c1.start();
        c2.start();
        c3.start();

        Thread.sleep(1000);


        Thread producer = new Thread(() -> {

            store.produce();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            store.produceMultiple();
        });

        producer.start();

        producer.join();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("\nFinal Products: " + store.product);
    }
}