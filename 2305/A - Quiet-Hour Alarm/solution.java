import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int d = sc.nextInt();
            int l = sc.nextInt();
            int r = sc.nextInt();
            int k = sc.nextInt();
 
            long cur = a;
            for (int ring = 1; ring <= k; ring++) {
                if (l <= cur && cur <= r) {
                    cur = r + 1L;
                }
            if (ring == k) {
                System.out.println(cur);
                break;
            }
        cur += d;
    }
}
 
sc.close();
}
}