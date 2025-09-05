import java.util.Scanner;

public class _19Unit_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int neg1 = 0;
            int pos1 = 0;
            for(int i =0;i<n;i++){
                arr[i] = sc.nextInt();
                if(arr[i]==1) pos1++;
                else neg1++;
            }
            // System.out.println(pos1+ " " + neg1);
            int count = 0;
            if(pos1<neg1){
                int diff = neg1 - pos1;
                diff = (diff + 1)/2;;
                // System.out.println(diff);
                count += diff;
                pos1 += diff;
                neg1 -= diff;
            }
            // System.out.println(pos1+ " " + neg1);
            if(neg1%2!=0) count++;
            System.out.println(count);
        }
        sc.close();
    }
}
