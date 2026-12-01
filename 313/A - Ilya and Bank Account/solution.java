import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
 
        if (n > 0) {
            System.out.print(n);
        } else {
        long opt1 = n / 10;
        long opt2 = (n / 100) * 10 + (n % 10);
        System.out.print(Math.max(opt1, opt2));}}}