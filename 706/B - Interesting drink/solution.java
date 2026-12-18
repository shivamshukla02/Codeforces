import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int p[] = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }
 
    Arrays.sort(p);
 
    int q = sc.nextInt();
    for (int j = 0; j < q; j++) {
        int m = sc.nextInt();
        int low = 0;
        int high = p.length;
 
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (p[mid] <= m) {
                low = mid + 1;
            } else {
            high = mid;
        }
}
 
System.out.println(low);
}
}
}