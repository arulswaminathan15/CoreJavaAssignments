package innerclasscollection;

import java.util.HashMap;
import java.util.Map;

public class HashMaps {

    public static void main(String[] args) {

        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Anand");
        employees.put(102, "Arun");
        employees.put(103, "Kumar");
        employees.put(104, "Ravi");
        employees.put(105, "Vijay");

        System.out.println("Employee Details:");

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {

            System.out.println(
                "Employee ID: " + entry.getKey() +
                " Employee Name: " + entry.getValue()
            );
        }
    }
}