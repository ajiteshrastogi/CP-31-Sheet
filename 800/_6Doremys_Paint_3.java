
import java.util.*;

public class _6Doremys_Paint_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            HashMap<Integer, Integer> mp = new HashMap<>();
            for(int i =1;i<=n;i++){
                int num = sc.nextInt();
                mp.put(num, mp.getOrDefault(num, 0) + 1);
            }
            if(mp.size()==1){
                System.out.println("YES"); 
            } 
            else if(mp.size()==2){
                Iterator<Integer> it = mp.values().iterator();
                int val1 = it.next();
                int val2 = it.next();
                int diff  = Math.abs(val1-val2);
                if(diff==0 || diff==1){
                    System.out.println("YES");
                }else{
                    System.out.println("NO");
                }
            }else{
                System.out.println("NO");
            }
        }

        sc.close();
    }
}
