package deadlock;

public class StringBufferBuilder {

    public static void main(String[] args) {

        StringBuffer sb1 = new StringBuffer("Java");

        sb1.reverse();

        System.out.println("Reversed Word: " + sb1);

   
        StringBuilder sb2 = new StringBuilder("Hello");

        sb2.append(" World");

        System.out.println("Appended Word: " + sb2);
    }
}