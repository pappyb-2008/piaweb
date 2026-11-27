

import java.util.Scanner;
public class homeWork_1 {
  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  System.out.println("4 orontoi too ogno vv:");
  int number = sc.nextInt();
  int n1 = number / 1000 ;
  int n2 = number / 100 % 10;
  int n3 = number / 10 % 10;
  int n4 = number % 10;
  int sum = n1+n2+n3+n4;
  
  System.out.printf("urwuu: %d%d%d%d" , n4, n3, n2, n1 );
  System.out.println("");
  System.out.printf("niilber: %d", sum);
  sc.close();
  }
}
