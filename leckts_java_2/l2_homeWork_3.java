import java.util.Scanner;

public class l2_homeWork_3 {
    public static void main(String[] args ) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Ilerhiilel:");
       String il = sc.nextLine().trim();
       int oprecion = -1;
       if(il.indexOf("+") != -1) {
        oprecion = il.indexOf("+");
       }
       else if(il.indexOf("-") != -1) {
        oprecion = il.indexOf("-");
       }
       else if(il.indexOf("*") != -1) {
        oprecion = il.indexOf("*");
       }
       else if(il.indexOf("/") != -1) {
        oprecion = il.indexOf("/");
       }
       else if(il.indexOf("%") != -1) {
        oprecion = il.indexOf("%");
       }
       else {
        System.out.println("temdegt oldsongvi!");
       }
    // double n1 = il.indexOf(0, oprecion);
    String opString = il.substring(oprecion, oprecion+1);
    String n = il.substring(0, oprecion); 
    String lN = il.substring(oprecion+1);
         double number = Double.parseDouble(n);
        double lastNumber = Double.parseDouble(lN);
      switch(opString) {
          case "+" : System.out.printf("= %.2f", number+lastNumber);
          break;
             case "-" : System.out.printf("= %.2f", number-lastNumber);
          break;
             case "*" : System.out.printf("= %.2f", number*lastNumber);
          break;
            case "%" : System.out.printf("= %.2f", number%lastNumber);
          break;
             case "/" : if(lastNumber!=0) {System.out.printf("= %.2f", number/lastNumber);
       } 
       else {
        System.out.println("0 huwaah bolmjgvi");
       }    
         break;
         default: System.out.println("Temdegt oldsongvi!");
          
      }



    }
}
