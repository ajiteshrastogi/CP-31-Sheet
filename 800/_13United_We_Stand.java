import java.util.ArrayList;
import java.util.Scanner;

public class _13United_We_Stand {
        
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i =0;i<n;i++){
                arr[i] = sc.nextInt();
            }
            int max = arr[0];
            ArrayList<Integer> list1 = new ArrayList<>();
            ArrayList<Integer> list2 = new ArrayList<>();

            for(int i =0;i<n;i++){
                max = Math.max(max, arr[i]);
            }
            for(int i = 0;i<n;i++){
                if(arr[i]==max){
                    list2.add(arr[i]);
                }else{
                    list1.add(arr[i]);
                }
            }
            if(list1.size()==0 || list2.size()==0){
                System.out.println(-1);
            }else{
                System.out.println(list1.size() + " " + list2.size());
               for(int num: list1){
                System.out.print(num + " ");
               }
               System.out.println();
               for(int num: list2){
                System.out.print(num+ " ");
               }
               System.out.println();
            }
            
        }
        sc.close();
    }
}
