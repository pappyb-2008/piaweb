import java.util.*;
public class class_work_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      //  int n = Integer.parseInt(sc.nextLine().trim());
        String[] day = { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday","Sunday"}; 
        double sum = 0;
        int d = 0;
        int k =0;
        int [] temp = new int[7];
        for (int i = 0; i < 7; i++) {
            temp[i] = Integer.parseInt(sc.nextLine().trim());
            sum += temp[i];
        }
         double average = sum / 7;
       int max= temp[0];
       for(int i=0; i<7; i++) { 
            if(temp[i] < max) {
                max = temp[i];
              d++;
            }
       }
       
       for(int i=0; i<7; i++) { 
            if(temp[i] > average)
             {
               k++;
   //           System.out.printf("%d days warmer than average : %s (%.2fC):%n", k , day[k], min);
             }
            }
       
        System.out.printf("Average temperature: %.2fC%n", average);
        System.out.printf("Maximum temperature : %s (%dC):%n", day[d], max);
        System.out.printf("%d days warmer than average :%n", k );
        
         for(int i=0; i<7; i++) { 
            if(temp[i] > average) {
                System.out.printf("%s (%dC)%n", day[i], temp[i]);
            }

        
    }
}
}

