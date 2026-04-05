import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a integer: ");
        if(sc.hasNextInt()){
            int integer =sc.nextInt();
            System.out.println("it is integer");
        }else{
            System.out.println("it is not integer");
        }
        sc.close();
        

        
    }
    
}
