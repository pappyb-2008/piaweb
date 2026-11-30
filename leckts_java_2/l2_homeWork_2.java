
import java.util.*;
public class l2_homeWork_2 {
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("a:");
    String a1 = sc.nextLine();
        System.out.print("b:");

    String b1 = sc.nextLine();
        System.out.print("c:");

    String c1 = sc.nextLine();
    Double a = Double.parseDouble(a1);
    Double b = Double.parseDouble(b1);
    Double c = Double.parseDouble(c1);
    if(a + b > c && a + c > b && b + c > a) {
      if((a+b)/2==c && (a+c)/2==b && (c+b)/2==a) {
         System.out.print("equilateral, ");
      }  
      else if(a==b  || a==c || c==b) {
      System.out.print("s, "); 
     }
     else if(a!=b && a!=c && b!=c) {
      System.out.print("eldew talt, ");
     }
      double m = Math.max(a,b);
   double max = Math.max(m,c);
   if(Math.pow(a,2)+Math.pow(b,2)+Math.pow(c,2)==2*Math.pow(max,2)) {
      System.out.print("Tegsh ontsogt mon");
   }
   else {
      System.out.print("Tegsh ontsott bish!");
   }
   }
   else {
      System.out.println("gurwaljin vvsehgvi!");
   }
 /**   double m = Math.max(a,b);
   double max = Math.max(m,c);
   if(Math.pow(a,2)+Math.pow(b,2)+Math.pow(c,2)==2*Math.pow(max,2)) {
      System.out.print("Tegsh ontsogt mon");
   }
   else {
      System.out.print("Tegsh ontsott bish!");
   } */

   sc.close();


 }   
}
