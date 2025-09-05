import java.util.Scanner;

public class _30Extremely_Round {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            if(n<=10) System.out.println(n);
            else {
                int digits = (int) Math.log10(n) + 1;
                int num = (int) Math.pow(10, digits-1);
                int total = ((9*(digits-1)) + (n / num));
                System.out.println(total);
            }
        }
    }
}
