package collection;

import java.util.*;

class Student {

    int rollNo;
    String name;
    int marks;
    String email;

    Student(int rollNo, String name, int marks, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.email = email;
    }

    public String toString() {
        return "Roll No: " + rollNo +
               ", Name: " + name +
               ", Marks: " + marks +
               ", Email: " + email;
    }
}

public class StudentExamination {

    public static void main(String[] args) {

        ArrayList<String> studentNames = new ArrayList<>();

        Deque<String> registrationQueue = new ArrayDeque<>();

        HashMap<Integer, Integer> marksMap = new HashMap<>();

        PriorityQueue<Student> ranking =
                new PriorityQueue<>(
                    (s1, s2) -> Integer.compare(s2.marks, s1.marks)
                );

        HashSet<String> emails = new HashSet<>();

        Stack<Student> recentStudents = new Stack<>();

        TreeSet<Integer> rollNumbers = new TreeSet<>();

        TreeMap<Integer, Student> sortedStudents = new TreeMap<>();

        Student s1 = new Student(103, "Anand", 85, "anand@gmail.com");
        Student s2 = new Student(101, "Arun", 95, "arun@gmail.com");
        Student s3 = new Student(102, "Kumar", 75, "kumar@gmail.com");

        Student[] records = {s1, s2, s3};

        for (Student s : records) {

            studentNames.add(s.name);
            registrationQueue.addLast(s.name);
            marksMap.put(s.rollNo, s.marks);
            ranking.add(s);
            emails.add(s.email);
            recentStudents.push(s);
            rollNumbers.add(s.rollNo);
            sortedStudents.put(s.rollNo, s);
        }

        System.out.println("1. Registered Students:");
        System.out.println(studentNames);

        System.out.println("\n2. Registration Queue:");
        System.out.println(registrationQueue);

        System.out.println("\n3. Student Marks:");
        System.out.println(marksMap);

        System.out.println("\n4. Student Ranking:");

        int rank = 1;

        while (!ranking.isEmpty()) {

            Student s = ranking.poll();

            System.out.println(
                rank + ". " + s.name + " - " + s.marks
            );

            rank++;
        }

        System.out.println("\n5. Unique Email IDs:");
        System.out.println(emails);

        System.out.println("\n6. Recently Registered Student:");
        System.out.println(recentStudents.peek());

        System.out.println("\n7. Sorted Roll Numbers:");
        System.out.println(rollNumbers);

        System.out.println("\n8. Students Sorted by Roll Number:");

        for (Map.Entry<Integer, Student> entry : sortedStudents.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}