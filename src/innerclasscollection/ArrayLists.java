package innerclasscollection;

import java.util.ArrayList;

public class ArrayLists{

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Anand");
        students.add("Arun");
        students.add("Kumar");
        students.add("Ravi");
        students.add("Vijay");

        System.out.println("Student Names:");

        for (int i = 0; i < students.size(); i++) {

            System.out.println(students.get(i));
        }
    }
}