import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner fs = new Scanner(System.in);
        int n = fs.nextInt();
        int k = fs.nextInt();
        int l = fs.nextInt();
        int c = fs.nextInt();
        int d = fs.nextInt();
        int p = fs.nextInt();
        int nl = fs.nextInt();
        int np = fs.nextInt();
 
        int totalDrinkToasts = (k * l) / nl;
        int totalLimeToasts = c * d;
        int totalSaltToasts = p / np;
 
        int minTotalToasts = Math.min(totalDrinkToasts, Math.min(totalLimeToasts, totalSaltToasts));
        int toastsPerFriend = minTotalToasts / n;
 
        System.out.println(toastsPerFriend);}}