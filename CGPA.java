import java.util.Scanner;

public class CGPA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double sub1 = scanner.nextDouble();
        double sub2 = scanner.nextDouble();
        double sub3 = scanner.nextDouble();
        double sub4 = scanner.nextDouble();
        double sub5 = scanner.nextDouble();
         System.out.println("Enter marks for 5 subjects (out of 100):");

        double percentage = (sub1 + sub2 + sub3 + sub4 + sub5) / 5;
        double cgpa = percentage / 9.5;

        System.out.printf("Your CGPA is: %.2f%n", cgpa);

        scanner.close();
    }
}