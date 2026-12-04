import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
     Scanner sc =  new Scanner(System.in);
     int n = sc.nextInt();
     int m = sc.nextInt();
     int tv[]=new int[n];
     for(int i=0;i<n;i++){
         tv[i]=sc.nextInt();}
         Arrays.sort(tv);
     int sum=0;
     for(int i=0;i<m;i++){
         if(tv[i]<0){
             sum+=Math.abs(tv[i]);}
         else break;}
         System.out.print(sum);}}