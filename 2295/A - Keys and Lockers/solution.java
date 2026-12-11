import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int minWhite = Integer.MAX_VALUE;
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
        for (int i = 0; i < n; i++) {
            if (a[i] % 3 != 2) {
                minWhite = Math.min(minWhite, a[i]);
            }
    }
 
if (minWhite == Integer.MAX_VALUE) {
    System.out.println("-1");
} else {
System.out.println(minWhite);
}
}
}
}