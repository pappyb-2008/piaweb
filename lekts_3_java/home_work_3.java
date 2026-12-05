import java.util.Scanner;
import java.io.FileWriter;
public class home_work_3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    boolean[][] seats = new boolean[5][8];
    File  fw = new FileWriter("seats1.txt");

    System.out.print("seat: ");
    String seat1 = sc.nextLine().trim();
    String[] parts = seat1.split(" ");
    int row = Integer.parseInt(parts[0]) - 1;
    int column = Integer.parseInt(parts[1]) - 1;
    // int row = Integer.parseInt(seat1.substring(0, 1)) - 1;       
    // int column = Integer.parseInt(seat1.substring(1, 2)) - 1;
    int rowseat = 0;
     int alrSeat = 0;
     if(row <=5 && column<=8 && row >=0 && column>=0)  {
    if (!seats[row][column]) {
      System.out.println("Suudal bvrtgegdlee.");
      alrSeat++;

    }
     else {
      seats[row][column] = true;
      System.out.println("Zahialsasn baina.");
     }
     if(row==0 && column==0) {
      for (int i = 0; i < seats.length; i++) {
        rowseat++;
        System.out.print(rowseat + " ");
        for (int j = 0; j < seats[i].length; j++) {
          if (seats[i][j] == seats[row][column]) {
            writer.print("x ");
          } else {
            fw.write("o ");
          }
        }
        fw.write("\n");
     
    }
    System.out.printf("Sul suudal: %d", 40-alrSeat);
}

  } else {
    System.out.print("suudal buruu baina");
  }
} }
