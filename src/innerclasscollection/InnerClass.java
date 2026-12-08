package innerclasscollection;

class Car {

    String carName = "BMW";

    class Engine {

        String engineType = "Petrol";

        void display() {
            System.out.println("Car Name: " + carName);
            System.out.println("Engine Type: " + engineType);
        }
    }
}

public class InnerClass {

    public static void main(String[] args) {

        Car car = new Car();

        Car.Engine engine = car.new Engine();

        engine.display();
    }
}