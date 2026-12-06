package operatorsandtypecasting;

public class StudentMarks {
    public static void main(String[] args) {

        int marks = 85;
        int total = 100;

        double percentage = ((double) marks / total) * 100;

        System.out.println("Marks: " + marks);
        System.out.println("Percentage: " + percentage + "%");
    }
}