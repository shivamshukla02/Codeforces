import java.io.*;
import java.util.*;
 
public class Main {
    public static void main(String[] args) throws Exception {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int a[]=new int[n];
       for(int i=0;i<n;i++){
           a[i]=sc.nextInt();}
       int c=1;
       int max = 1;
       for(int i=0;i<n-1;i++){
           if(a[i+1]>=a[i]){
               c++;
               if(c>max){
                   max=c;}}
                   else c=1;}
                   System.out.print(max);}}