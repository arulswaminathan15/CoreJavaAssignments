package corejavatest;

import java.util.ArrayList;
import java.util.Scanner;

public class GivenCity {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Salem");
        cities.add("Chennai");
        cities.add("Coimbatore");
        cities.add("Madurai");
        cities.add("Trichy");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter city to search: ");
        String search = sc.nextLine();
        if (cities.contains(search)) {
            System.out.println(search + " is present");
        }
        else {
            System.out.println(search + " is not present");
        }
        sc.close();
    }
}
