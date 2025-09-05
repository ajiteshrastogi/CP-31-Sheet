
import java.util.*;

public class _7Dont_Try_to_Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            sc.nextLine();
            String x = sc.nextLine();
            String s = sc.nextLine();
            int count = 0;
            String str = x;
            while (!str.contains(s) && count <10) {
                str = str + str;
                count++;
            }
            if(count>=10) count = -1;
            System.out.println(count);
              
        }

        sc.close();
    }
}
