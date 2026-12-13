import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int a[] = new int[12];
        for (int i = 0; i < 12; i++) {
            a[i] = sc.nextInt();
        }
 
    if (k == 0) {
        System.out.print("0");
        return;
    }
 
Arrays.sort(a);
int c = 0;
int sum = 0;
for (int i = 11; i >= 0; i--) {
    sum += a[i];
    c++;
    if (sum >= k) {
        System.out.print(c);
        return;
    }
}
 
System.out.print("-1");
}
}