package lambda;

@FunctionalInterface
interface Student {
    void display();
}

public class FuntionalInterface {
    public static void main(String[] args) {

        String name = "Arul";
        int age = 22;
        String department = "Java";

        Student s = () -> {
            System.out.println("Student Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Department: " + department);
        };

        s.display();
    }
}
