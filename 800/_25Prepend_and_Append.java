
import java.util.Scanner;

public class _25Prepend_and_Append {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            sc.nextLine();
            String str = sc.nextLine();
            int i =0;
            int j = n-1;
            int count = 0;
            while (i<j && i<n && j>0) {
                if(str.charAt(i)!=str.charAt(j)) count++;
                else break;
                i++;
                j--;
            }
            System.out.println(n-count-count);

        }
        sc.close();
    }
}
