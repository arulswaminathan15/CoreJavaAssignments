package lambda;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class LambdaCalculator {
    public static void main(String[] args) {

        Calculator add = (a, b) -> a + b;
        System.out.println("Addition: " + add.calculate(20, 10));

        Calculator sub = (a, b) -> a - b;
        System.out.println("Subtraction: " + sub.calculate(20, 10));

        Calculator mul = (a, b) -> a * b;
        System.out.println("Multiplication: " + mul.calculate(20, 10));

        Calculator div = (a, b) -> a / b;
        System.out.println("Division: " + div.calculate(20, 10));
    }
}