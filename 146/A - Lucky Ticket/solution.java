import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        String s = sc.next(); 
 
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = s.charAt(i) - '0'; 
        }
 
    for (int i = 0; i < n; i++) {
        if (arr[i] != 4 && arr[i] != 7) {
            System.out.println("NO");
            return; 
        }
}
 
int firstHalf = 0;
int secondHalf = 0;
 
for (int i = 0; i < n / 2; i++) {
    firstHalf += arr[i];
}
 
for (int i = n / 2; i < n; i++) {
    secondHalf += arr[i];
}
 
if (firstHalf == secondHalf) {
    System.out.println("YES");
} else {
System.out.println("NO");
}
}
}