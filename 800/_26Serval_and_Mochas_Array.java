import java.util.Scanner;
 
public class _26Serval_and_Mochas_Array{
    private static int gcd(int a, int b){
        if(a<b) return gcd(b,a);
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            boolean flag = false;
            loop:
            for(int i = 0; i < arr.length; i++){
                for(int j = i+1; j < arr.length; j++){
                    if(gcd(arr[i],arr[j]) <= 2){
                        flag = true;
                        break loop;
                    }
                }
            }
            System.out.println(flag?"Yes":"No");
        }
    }
}




// import java.util.Scanner;

// public class _26Serval_and_Mochas_Array {
//     public static int gcd(int a, int b) {
//         while (b != 0) {
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         return a;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         while (t-->0) {
//             int n = sc.nextInt();
//             int[] arr = new int[n];
//             for(int i =0;i<n;i++){
//                 arr[i] = sc.nextInt();
//             }
//             int [] dp = new int[n];
//             dp[0] = arr[0];
//             for(int i =1;i<n;i++){
//                 dp[i] = gcd(dp[i-1], arr[i]);
//             }
//             boolean flag = true;
//             for(int i=1;i<n;i++){
//                 if(dp[i]>i+1){
//                     flag = false;
//                     break;
//                 }
//             }
//             if(!flag)System.out.println("NO");
//             else System.out.println("YES");

//         }
//         sc.close();
//     }
// }
