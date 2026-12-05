import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int c=n;
        for(int i=1;i<=c;i++){
            if(i%m==0){
                c+=1;}}
                System.out.print(c);}}