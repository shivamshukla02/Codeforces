import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
 
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
        Arrays.sort(a);
 
        int c = 1;
        int max = 1;
 
        for (int i = 0; i < n - 1; i++) {
            if (a[i + 1] - a[i] <= k) {
                c++;
            } else {
            c = 1;
        }
    if (c > max) {
        max = c;
    }
}
 
System.out.println(n - max);
}
}
}