import  java.util.Scanner;
public class encrypt{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the grade encrypted from(A to Z):");
        char encryptedgrade = sc.next().charAt(0); //  sc.next().charAt(0) to read a single character
        char decryptedgrade = (char)(encryptedgrade - 8);
        System.out.println(" decryptedgrade" +  decryptedgrade  );
        sc.close();



    }
}