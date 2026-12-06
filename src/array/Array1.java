package array;

import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[10];

        int highest = 0;
        int lowest = 100;
        int pass = 0;
        int fail = 0;
        int total = 0;

        System.out.println("Enter 10 student marks:");

        for (int i = 0; i < 10; i++) {
            marks[i] = sc.nextInt();

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }

            if (marks[i] >= 35) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("Student Marks:");

        for (int i = 0; i < 10; i++) {
            System.out.println(marks[i]);
        }

        double average = (double) total / 10;

        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Average: " + average);
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);

        sc.close();
    }
}
