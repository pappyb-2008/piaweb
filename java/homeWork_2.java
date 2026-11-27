import java.util.Scanner;
public class homeWork_2 {
    public static void main(String[] args) {
 
     Scanner s = new Scanner(System.in); 
     System.out.print("a b c :");
       int a = s.nextInt();
       int b = s.nextInt();
       int c = s.nextInt();
       if(a+b>c && a+c>b && b+c>a){
       double P = a+b+c;
       double P_2 = P/2;
       double s1 =  P_2 * (P_2-a) * (P_2-b) * (P_2-c);
       double S = (Math.sqrt(s1)); 
       System.out.printf("%.2f", P);
       System.out.println("");
       System.out.printf("%.2f", S);
    }
    else {
        System.out.println("gurwaljin bish");
    }

    }

}
