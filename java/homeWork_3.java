import java.util.Scanner;
/**
 * homeWork_3
 */
public class homeWork_3 {
    public static void main(String[] args) {
       
    Scanner sc = new Scanner(System.in);
    System.out.print("x1 y1:");
    int x1 = sc.nextInt();
    int y1 = sc.nextInt();
    System.out.println("");
    System.out.print("x2 y2:");
    int x2 = sc.nextInt();
    int y2 = sc.nextInt();
    double D = Math.hypot(x2-x1, y2-y1); /*D= Urt */
    double A = Math.atan2(y2-y1, x2-x1); /*A=radian */
    Double G = Math.toDegrees(A);  /* G=ontsog */
    System.out.printf("%.2f" , D);
    System.out.println("");
    System.out.printf("%.2f", G);




}
    
}

