import java.util.Scanner;

public class _16Desorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i =0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            boolean isUnsort = false;
            boolean isEqual = false;
            int minDiff = Integer.MAX_VALUE;
            for(int i =0;i<n-1;i++){
                if(arr[i]>arr[i+1]) isUnsort = true;
                else if(arr[i]==arr[i+1]) isEqual = true;
                else{
                    minDiff = Math.min(minDiff, arr[i+1]-arr[i]); 
                }
            }
            if(isUnsort) System.out.println(0);
            else if (isEqual) System.out.println(1);
            else{
                int ans = (minDiff / 2) +1;
                System.out.println(ans);
            }

        }
        sc.close();
    }
}
