import java.util.Scanner;

public class _31Two_Permutations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int prefix = sc.nextInt();
            int suffix = sc.nextInt();
            if(n==prefix && prefix==suffix) System.out.println("Yes");
            else if((prefix+suffix) >= (n-1)) System.out.println("No");
            else System.out.println("Yes");
        }
        sc.close();
    }
}
