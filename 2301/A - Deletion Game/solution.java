import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
        int ans = 0;
 
        for (int i = 0; i < n; i++) {
            boolean found = false;
 
            for (int j = 0; j < i; j++) {
                for (int k = j; k < i; k++) {
 
                    if (a[j] + a[k] == a[i]) {
                        found = true;
                        break;
                    }
            }
 
        if (found) {
            break;
        }
}
 
if (found) {
    ans++;
}
}
 
System.out.println(ans);
}
 
sc.close();
}
}