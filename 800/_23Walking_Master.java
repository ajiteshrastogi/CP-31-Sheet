import java.util.Scanner;

public class _23Walking_Master {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int xA = sc.nextInt();
            int yA = sc.nextInt();
            int xD = sc.nextInt();
            int yD = sc.nextInt();
            int yDiff = Math.abs(yA-yD);
            int xMax = xA + yDiff;
            if(yD<yA)System.out.println(-1);
            else if(yA==yD && xD>xA)System.out.println(-1);
            else if(xD>xMax)System.out.println(-1);
            else{
                int idealX = Math.abs(xA + yDiff - xD);
                System.out.println(idealX + yDiff);
            }
        }
        sc.close();
    }
}
