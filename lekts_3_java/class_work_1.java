import java.util.*;
public class class_work_1 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = Integer.parseInt(sc.nextLine().trim());
    boolean isPrime = true;
    if (n < 1) {
      System.out.println("that's number is not prime");
    } else {
      for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) {
          isPrime = false;
          System.out.printf("%d -  anhnii too bish (%d-t huwaagdana)%n", n, i);
          break;
        } 
        if (isPrime == true) {
          System.out.printf("%d - anhnii too%n", n);
          break;
          
        }
      }

      for (int i = 2; i <= n; i++) {
        isPrime = true;
        for (int j = 2; j < i; j++) {
          if (i % j == 0) {
            isPrime = false;
          }

        }
        if (isPrime == false) {
          continue;
        }

        if (isPrime == true) {
          if (i == 2) {
            System.out.printf("2..%d: ", n);
          }
          System.out.printf(i + " ");
        }

      }
    }

  }
}