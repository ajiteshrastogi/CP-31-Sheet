import java.util.*;

public class _28Make_it_Beautiful {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            ArrayList<Integer> list = new ArrayList<>();
            for(int i =1;i<=n;i++){
                list.add(sc.nextInt());
            }
            int num = list.get(0);
            boolean flag = false;

            for (int i = 1; i < n; i++) {  
                if (num != list.get(i)) {
                    flag = true;
                    break;
                }
            }

            if(flag){
                Collections.reverse(list);
                if(n >= 2 && list.get(0)==list.get(1)){
                    list.add(1,list.get(n-1));
                    list.remove(n);
                }
                System.out.println("YES");
                for(int arr: list){
                    System.out.print(arr+ " ");
                }
                System.out.println();
            }else{
                System.out.println("NO");
            }

        }
        sc.close();
    

    }
}
