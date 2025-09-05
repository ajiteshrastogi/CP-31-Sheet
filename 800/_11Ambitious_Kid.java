import java.util.Scanner;

public class _11Ambitious_Kid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int minPos = 1000000 ;
        int maxNeg = -1000000;
        for(int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
            if(arr[i]<0) maxNeg = Math.max(maxNeg, arr[i]);
            else minPos = Math.min(minPos, arr[i]);
        }
        int ans = Math.min(minPos-0, 0-maxNeg);
        System.out.println(ans);
        sc.close();
    }
}
