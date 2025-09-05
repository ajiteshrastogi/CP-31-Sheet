import java.util.Scanner;

public class _27One_and_Two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            int count = 0;
            for(int i =0;i<n;i++){
                arr[i] = sc.nextInt();
                if(arr[i]==2)count++;
            }
            if(count%2!=0)System.out.println(-1);
            else{
                count = count/2;
                int i = 0;
                int idx = 0;
                while(count!=0 && i<n){
                    if(arr[i]==2){
                        count--;
                        idx = i;
                    }
                    i++;
                }
                System.out.println(idx+1);
            }
        }
        sc.close();
    }
    
}