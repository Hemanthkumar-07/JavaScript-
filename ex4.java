import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter kilometer: ");
        float kilometer = sc.nextFloat();

        float miles = kilometer * 0.621371f; // conversion
        System.out.println("Converted to miles: " + miles);
    }
}
