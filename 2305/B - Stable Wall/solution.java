import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            String[] rows = new String[n];
 
            for (int i = 0; i < n; i++) {
                rows[i] = sc.next();
            }
 
        Arrays.sort(rows, (a, b) -> {
            int ca = 0, cb = 0;
            for (int i = 0; i < a.length(); i++) if (a.charAt(i) == '#') ca++;
            for (int i = 0; i < b.length(); i++) if (b.charAt(i) == '#') cb++;
            return Integer.compare(ca, cb);
        });
 
    boolean ok = true;
    for (int i = 0; i < n - 1; i++) {
        String top = rows[i];
        String bottom = rows[i + 1];
        for (int j = 0; j < m; j++) {
            if (top.charAt(j) == '#' && bottom.charAt(j) != '#') {
                ok = false;
                break;
            }
    }
if (!ok) break;
}
 
System.out.println(ok ? "YES" : "NO");
}
}
}