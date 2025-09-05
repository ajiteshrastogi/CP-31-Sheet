import java.util.Scanner;

public class _18Grasshopper_on_a_Line {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            if(n%k!=0) {
                System.out.println(1);
                System.out.println(n);
            }else{
                System.out.print(2);
                System.out.println();
                System.out.print(n-1 + " " + 1);
                System.out.println();
            }
        }
        sc.close();
    }
}
