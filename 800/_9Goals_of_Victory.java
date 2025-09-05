import java.util.Scanner;

public class _9Goals_of_Victory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int sum =0;
            for(int i =0;i<n-1;i++){
                int num = sc.nextInt();
                sum += num;
            }
            System.out.println(sum*(-1));
        }

        sc.close();
    }
}
