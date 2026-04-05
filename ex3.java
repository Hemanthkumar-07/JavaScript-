import java.util.Scanner;
public class ex3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter name: ");
        String   name = sc.nextLine();

        System.out.println("have nice to you sai" + name  + "!");
        sc.close();


    }
}