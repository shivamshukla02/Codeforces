import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int a[] = new int[n];
        int l[] = new int[m];
 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
    for (int i = 0; i < m; i++) {
        l[i] = sc.nextInt();
    }
 
boolean seen[] = new boolean[100001];
int count[] = new int[n];
int unique = 0;
 
for (int i = n - 1; i >= 0; i--) {
    if (!seen[a[i]]) {
        seen[a[i]] = true;
        unique++;
    }
count[i] = unique;
}
 
for (int i = 0; i < m; i++) {
    System.out.println(count[l[i] - 1]);
}
}
}