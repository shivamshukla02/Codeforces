import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
 
        int totalh = a;
        int used = a;
 
        while (used >= b) {
            int newCandles = used / b;
            int left = used % b;
            totalh += newCandles;
            used = newCandles + left;
        }
 
    System.out.print(totalh);
}
}