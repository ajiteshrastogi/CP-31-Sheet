import java.util.Scanner;

public class _1Halloumi_Boxes {
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false; // Not sorted
            }
        }
        return true; // Sorted
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--> 0) {
            int n = sc.nextInt();
            int l = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            if(isSorted(arr)==true) System.out.println("YES");
            else if(l==1)System.out.println("NO");
            else System.out.println("YES");
        }
        sc.close();
    }
}