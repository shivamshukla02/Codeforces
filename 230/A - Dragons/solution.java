import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();}
    for (int i = 0; i < n - 1; i++) {
        for (int j = i + 1; j < n; j++) {
            if (x[i] > x[j]) {
                int tempX = x[i];
                x[i] = x[j];
                x[j] = tempX;
                int tempY = y[i];
                y[i] = y[j];
                y[j] = tempY;}}}
for (int i = 0; i < n; i++) {
    if (s > x[i]) {
        s += y[i];
    } else {
    System.out.println("NO");
    return;}}
System.out.println("YES");}}