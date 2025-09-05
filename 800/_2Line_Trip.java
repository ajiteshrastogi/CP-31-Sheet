
import java.util.Scanner;

public class _2Line_Trip{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--> 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] dist = new int[n];
            for(int i=0;i<n;i++){
                dist[i] = sc.nextInt();
            }
            int max = dist[0];
            for(int i=1;i<n;i++){
                int diff = dist[i] - dist[i-1];
                max = Math.max(max, diff);
            }
            int num = x - dist[n-1];
            num = num *2;
            max = Math.max(max, num);
            System.out.println(max);
        }
        sc.close();
    }
}