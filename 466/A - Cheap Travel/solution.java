import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        long a = sc.nextLong();
        long b = sc.nextLong();
 
        long allSingles = n * a;
        long mixAndMatch = (n / m) * b + (n % m) * a;
        long allBundles = ((n + m - 1) / m) * b;
 
        long answer = Math.min(allSingles, Math.min(mixAndMatch, allBundles));
        System.out.println(answer);
    }
}