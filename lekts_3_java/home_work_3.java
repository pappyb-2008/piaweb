import java.util.Scanner;
public class home_work_3 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       boolean[][] seats = new boolean[5][8];
        // Example 5x5 seat arrangement
    /**    System.out.print("seat: ");
       String seat1 = sc.nextLine().trim();
       String[] parts = seat1.split(" ");
       int row = Integer.parseInt(parts[0]) - 1;
       int column = Integer.parseInt(parts[1]) - 1; // Convert number to column index
     /**   int row = Integer.parseInt(seat1.substring(0,1)) - 1; // Convert number to column index       
       int column = Integer.parseInt(seat1.substring(1,2)) - 1;
       System.out.printf("%d", column); // Convert number to row index */
       int rowIndex= 0;
       int columnIndex = 0;
       if(seats[row][column]) {
           System.out.println("Seat is already taken.");
        for (int i=0 ; i<seats.length; i++) {
            for (int j=0; j<seats[i].length; j++) {
                if(seats[i][j]==seats[row][column]) {
                    System.out.print("x");
                }
                else {
                    System.out.print("o"); }

                /**   if (!seats[i][j]) {
                    rowIndex = i;
                    columnIndex = j;
                    break; 
                } */
                
            }
                            System.out.println("");

        }                

       } else {
           seats[row][column] = true; // Mark the seat as taken
           System.out.println("Seat booked successfully.");
       }

    
    }
}
