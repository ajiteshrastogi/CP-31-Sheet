
import java.util.Scanner;

public class _14Buttons {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int F = sc.nextInt();
            int S = sc.nextInt();
            int A = sc.nextInt();
            if(A%2!=0) F++;
            if(F>S)System.out.println("First");
            else System.out.println("Second");
        }
        sc.close();
    }    
}