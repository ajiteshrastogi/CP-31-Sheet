import java.util.Scanner;

public class _20Twin_Permutations {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i =0;i<n;i++){
                arr[i] = sc.nextInt();   
            }
            for(int i =0;i<n;i++){
                System.out.print(n+1-arr[i]+ " ");   
            }
            System.out.println();
        }
        sc.close();
    }
}























// public class _20Twin_Permutations {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         while (t-->0) {
//             int n = sc.nextInt();
//             int[] arr = new int[n];
//             for(int i =0;i<n;i++){
//                 arr[i] = sc.nextInt();
//             }
//             ArrayList<Integer> list = new ArrayList<>();
//            for(int i = 0;i<n;i++){
//                 int j= i+1;
//                 if(i==n-1){
//                     j=n-1;
//                     while(arr[j]<arr[j-1] && j>0){
//                         j--;
//                     }
//                     list.add(arr[j-1]);
//                 }
//                 if(arr[j]>=arr[i]){
//                     list.add(arr[i]);
//                 }else if(arr[j]<arr[i]){
//                     while(arr[j]>arr[j+1] && j<n-1){
//                         j++;
//                     }
//                     list.add(arr[j+1]);
//                 }
//             }
//             System.out.println(list);
//         }
//         sc.close();
//     }
// }
