import java.util.Scanner;

public class _17Forbidden_Integer {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int x = sc.nextInt();
            if(x!=1){
                System.out.println("YES");
                System.out.println(n);
                for(int i =1 ;i<=n;i++){
                    System.out.print(1+ " ");
                }
                System.out.println();
            }else{
                if(n%2==0 && k>=2){
                    System.out.println("YES");
                    int num = n/2;
                    System.out.println(num);
                    for(int i =0;i<num;i++){
                        System.out.print(2 + " ");
                    }
                    System.out.println();
                }
                else if(n != 1 && n%2!=0 && k>=3){
                        System.out.println("YES");
                        n = n - 3;
                        int num = n/2;
                        System.out.println(num+1);
                        System.out.print(3 + " ");
                        for (int i = 0; i < num; i++) {
                            System.out.print(2+ " ");
                        }
                        System.out.println();
                    
                }
                else{
                    System.out.println("NO");
                }
            }
        }
    }
}









// import java.util.Scanner;

// public class _17Forbidden_Integer {
//      public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         while (t-->0) {
//             int n = sc.nextInt();
//             int k = sc.nextInt();
//             int x = sc.nextInt();
//             if(x!=1){
//                 System.out.println("YES");
//                 System.out.println(n);
//                 for(int i =1 ;i<=n;i++){
//                     System.out.print(1+ " ");
//                 }
//                 System.out.println();
//             }else{
//                 int mod = n%k;
//                 if(k==1) System.out.println("No");
//                 else if(mod!=1){
//                     System.out.println("YES");
//                     int num = n/k;
//                     if(mod!=0){
//                         System.out.println(num+1);
//                         System.out.print(mod+ " ");
//                     }else{
//                         System.out.println(num);
//                     }
//                     for(int i =0;i<num;i++){
//                         System.out.print(k+ " ");
//                     }
//                     System.out.println();
//                 }else{
//                     int new_k = k - 1;
//                     if(new_k==x)System.out.println("NO");
//                     else{
//                         System.out.println("Yes");
//                         int new_mod = n%new_k;
//                         int num = n/new_k;
//                         if(new_mod!=0){
//                             System.out.println(num+1);
//                             System.out.print(new_mod +" ");
//                         }
//                         else{
//                             System.out.println(num);
//                         }
//                         for(int i =0;i<num;i++){
//                             System.out.print(new_k+ " ");
//                         }
//                         System.out.println();
//                     }

//                 }
//             }
//         }
//         sc.close();
//     }
// }
