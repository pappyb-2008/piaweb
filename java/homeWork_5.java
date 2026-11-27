import javax.sound.midi.SysexMessage;

/** import java.util.Scanner; */


public class homeWork_5 {
    static class  Rectangle {
    double width;
    double height;    
double area() {
 return width * height ; 
 
}
double perimeter() {
     return 2*(width + height);
}
 }
public static void main(String[] args) {
          
          Rectangle r1 = new Rectangle();
          Rectangle r2 = new Rectangle();
          r1.width = 4;
          r1.height = 5;
          r2.width = 3;
          r2.height = 8;
          System.out.print("area:");
          System.out.print(r1.area());
          System.out.print(" ");
          System.out.println( r2.area());
          System.out.print("premiter:");
          System.out.print(r1.perimeter());
          System.out.print(" ");
          System.out.println( r2.perimeter());
          double max = Math.max(r1.area(), r2.area());
          System.out.printf("maxArea:" + max);       
        
    } 
}

