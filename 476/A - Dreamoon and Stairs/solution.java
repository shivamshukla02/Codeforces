import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
 
        int minmoves = (n + 1) / 2;
        boolean found = false;
 
        for (int i = minmoves; i <= n; i++) {
            if (i % m == 0) {
                System.out.println(i);
                found = true; 
                break;        
            }
    } 
 
if (!found) {
    System.out.println("-1");
}
}
}