package array;

public class  Array3{
    public static void main(String[] args) {

        int[][][] marks = {
            {
                {85, 90, 75},
                {80, 95, 70}
            },
            {
                {65, 88, 92},
                {78, 85, 60}
            }
        };

        int overallHighest = 0;

        for (int i = 0; i < 2; i++) {

            int departmentHighest = 0;

            System.out.println("Department " + (i + 1));

            for (int j = 0; j < 2; j++) {

                int total = 0;

                System.out.println("Class " + (j + 1) + " Marks:");

                for (int k = 0; k < 3; k++) {

                    System.out.println(marks[i][j][k]);

                    total += marks[i][j][k];

                    if (marks[i][j][k] > departmentHighest) {
                        departmentHighest = marks[i][j][k];
                    }

                    if (marks[i][j][k] > overallHighest) {
                        overallHighest = marks[i][j][k];
                    }
                }

                double average = (double) total / 3;

                System.out.println("Class Average: " + average);
            }

            System.out.println("Department Highest: " + departmentHighest);
            System.out.println();
        }

        System.out.println("Overall Highest Mark: " + overallHighest);
    }
}
