
import java.util.Scanner;

public class _3Cover_in_Water {
    public static int solve(String str, int n){
        int count = 0;
        for(int i = 0;i<n;i++){
            if(i<n-2 && str.charAt(i)==str.charAt(i+1) && str.charAt(i+1)==str.charAt(i+2) && str.charAt(i)=='.'){
                return 2;
            }else{
                if(str.charAt(i)=='.'){
                    count++;
                }
            }
        }
        return count ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t--> 0) {
            int n = sc.nextInt();
            sc.nextLine();
            String str = sc.nextLine();
            int ans = solve(str, n);
            System.out.println(ans);
        }
        sc.close();
    }
    
}