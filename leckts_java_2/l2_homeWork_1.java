import java.util.*;
/** import java.time.Year; */
public class l2_homeWork_1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in); 
         System.out.println("register:");
         String  r1 = sc.nextLine().toUpperCase().trim();
          if(r1.length() > 10) {
            System.out.println("Buruu dugaar!");
    }
        else if(r1.length() == 10) {
            String year = r1.substring(2,4);
           String m = r1.substring(4,6);
            int month = Integer.parseInt(m);
            String day = r1.substring(6,8);
            int lastDay =  Integer.parseInt(day);
        
        if(month>20 && month<=32) {
             int finalYear = 2000 + Integer.parseInt(year);
             int finalMonth = month - 20;
            System.out.printf("%d-%02d-%02d", finalYear ,finalMonth, lastDay );
        }
        else if(month<=12 && month>0)  {
          int finalYear = 1900 + Integer.parseInt(year);
          System.out.printf("%d-%02d-%02d", finalYear, month,lastDay);
         }
         else {
               System.out.println("Buruu register baina!");
         }   
    }
    else{
        System.out.println("Buruu dugaaar!");
    }
    }
}
