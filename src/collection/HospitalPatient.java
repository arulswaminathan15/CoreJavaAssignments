package collection;

import java.util.*;

class Patient {

    int id;
    String name;
    int age;
    String contact;
    int priority;

    Patient(int id, String name, int age, String contact, int priority) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.priority = priority;
    }

    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Age: " + age +
               ", Contact: " + contact +
               ", Priority: " + priority;
    }
}

public class HospitalPatient {

    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<>();

        Deque<Patient> waitingList = new ArrayDeque<>();

        HashMap<Integer, Patient> patientMap = new HashMap<>();

        PriorityQueue<Patient> emergency =
                new PriorityQueue<>(
                    Comparator.comparingInt(p -> p.priority)
                );

        HashSet<String> contacts = new HashSet<>();

        Stack<Patient> recentPatients = new Stack<>();

        TreeSet<Integer> patientIds = new TreeSet<>();

        TreeMap<Integer, Patient> sortedPatients = new TreeMap<>();

        Patient p1 = new Patient(103, "Anand", 25, "9876543210", 2);
        Patient p2 = new Patient(101, "Arun", 30, "9876543211", 1);
        Patient p3 = new Patient(102, "Kumar", 45, "9876543212", 3);

        Patient[] records = {p1, p2, p3};

        for (Patient p : records) {

            patients.add(p);
            patientMap.put(p.id, p);
            contacts.add(p.contact);
            patientIds.add(p.id);
            sortedPatients.put(p.id, p);

            emergency.add(p);
            waitingList.addLast(p);
            recentPatients.push(p);
        }

        System.out.println("1. All Patients:");

        for (Patient p : patients) {
            System.out.println(p);
        }

        System.out.println("\n2. Consultation Waiting List:");

        for (Patient p : waitingList) {
            System.out.println(p.name);
        }

        System.out.println("\n3. Patient Details:");

        for (Map.Entry<Integer, Patient> entry : patientMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("\n4. Emergency Priority:");

        while (!emergency.isEmpty()) {
            System.out.println(emergency.poll().name);
        }

        System.out.println("\n5. Unique Contact Numbers:");
        System.out.println(contacts);

        System.out.println("\n6. Recently Visited Patient:");
        System.out.println(recentPatients.peek());

        System.out.println("\n7. Sorted Patient IDs:");
        System.out.println(patientIds);

        System.out.println("\n8. Patients Sorted by ID:");

        for (Map.Entry<Integer, Patient> entry : sortedPatients.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}