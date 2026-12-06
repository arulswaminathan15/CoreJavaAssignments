package array;

public class Array2 {
    public static void main(String[] args) {

        int[][] marks = {
            {85, 90, 75, 80},
            {65, 95, 70, 88},
            {92, 78, 85, 60}
        };

        int overallTopper = 0;

        for (int i = 0; i < 3; i++) {

            int total = 0;
            int highest = 0;

            System.out.println("Class " + (i + 1) + " Marks:");

            for (int j = 0; j < 4; j++) {

                System.out.println(marks[i][j]);

                total += marks[i][j];

                if (marks[i][j] > highest) {
                    highest = marks[i][j];
                }

                if (marks[i][j] > overallTopper) {
                    overallTopper = marks[i][j];
                }
            }

            System.out.println("Total Marks: " + total);
            System.out.println("Highest Mark: " + highest);
            System.out.println();
        }

        System.out.println("Overall Topper Mark: " + overallTopper);
    }
}
