package oops;
class Employee {

    String name;
    int id;
    double salary;

    void displayEmployee() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee {

    String programmingLanguage;

    void displayDeveloper() {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

public class Inheritance {
    public static void main(String[] args) {

        Developer d = new Developer();

        d.name = "Arul";
        d.id = 101;
        d.salary = 30000;
        d.programmingLanguage = "Java";

        d.displayDeveloper();
    }
}