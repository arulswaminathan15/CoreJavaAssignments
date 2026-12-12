package corejavatest;

public class SecondLagest {
    public static void main(String[] args) {

        int[] arr = {10, 25, 30, 15, 40};

        int largest = arr[0];
        int secondLargest = arr[0];
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                found = true;
            }
            else if (arr[i] < largest &&
                    (!found || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                found = true;
            }
        }

        if (found) {
            System.out.println("Second Largest: " + secondLargest);
        } else {
            System.out.println("Second largest number not found");
        }
    }
}