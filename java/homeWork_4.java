import java.util.Scanner;
public class homeWork_4 {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("P:");
      long P = sc.nextLong();
      System.out.print("хүү(жил):");
      int X = sc.nextInt();
      System.out.print("Сар:");
      int  S = sc.nextInt();
     double r= X/1200.0; /*r= month PAyment хүү*/

     double monthlyPay = P * r * (Math.pow(1+r, S)) / ((Math.pow(1+r,S) - 1)); 
     double totalInterest = (monthlyPay * S) - P;
     double totalRepayment = P + totalInterest;
     System.out.printf("Сарын төлөлт:%,d$", Math.round(monthlyPay));
     System.out.println("");
     System.out.printf("Нийт: %,d$" , Math.round(totalRepayment));
     System.out.println("");
     System.out.printf("Нийт хүү:%,d$", Math.round(totalInterest));

 


  }  
}
