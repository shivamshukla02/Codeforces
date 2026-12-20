import java.util.*;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];
 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sorted[i] = a[i];
        }
 
    Arrays.sort(sorted);
 
    int l = 0;
    while (l < n && a[l] == sorted[l]) {
        l++;
    }
 
if (l == n) {
    System.out.println("yes");
    System.out.println("1 1");
    return;
}
 
int r = n - 1;
while (r >= 0 && a[r] == sorted[r]) {
    r--;
}
 
int left = l;
int right = r;
while (left < right) {
    int temp = a[left];
    a[left] = a[right];
    a[right] = temp;
    left++;
    right--;
}
 
boolean ok = true;
for (int i = 0; i < n; i++) {
    if (a[i] != sorted[i]) {
        ok = false;
        break;
    }
}
 
if (ok) {
    System.out.println("yes");
    System.out.println((l + 1) + " " + (r + 1));
} else {
System.out.println("no");
}
}
}