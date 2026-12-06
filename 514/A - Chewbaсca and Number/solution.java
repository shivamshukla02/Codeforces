import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong();
 
        ArrayList<Integer> list = new ArrayList<>();
        while (x > 0) {
            int temp = (int) (x % 10);
            list.add(temp);
            x /= 10;                   
        }
 
    long num = 0;
    for (int i = list.size() - 1; i >= 0; i--) {
        int digit = list.get(i);
        if (digit >= 5) {
            if (i == list.size() - 1 && digit == 9) {
                num = num * 10 + digit;
            } else {
            num = num * 10 + (9 - digit);
        }
} else {
num = num * 10 + digit;
}
}
 
System.out.print(num);
}
}