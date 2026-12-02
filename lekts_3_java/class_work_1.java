import java.util.*;
public class class_work_1 {

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = Integer.parseInt(sc.nextLine().trim());
    for(int i = 2; i<n ; i++) {
        boolean isPrime = true;
        for(int j = 2; j<i ; j++) {
      if(n%j==0) {
        isPrime = false;
        break;
      }
      }
    
    if(isPrime) {
      System.out.printf("%d", isPrime);
      
    }
    }
     



    
  }
}