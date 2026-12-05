import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

        static boolean[][] seats = new boolean[5][8];

        // Өмнөх захиалгыг файлаас унших
        public static void loadSeats() {
                File file = new File("seats.txt");

                if (!file.exists()) {
                        return;
                }

                try {
                        Scanner reader = new Scanner(file);

                        for (int i = 0; i < 5; i++) {
                                for (int j = 0; j < 8; j++) {
                                        if (reader.hasNextBoolean()) {
                                                seats[i][j] = reader.nextBoolean();
                                        }
                                }
                        }

                        reader.close();

                } catch (IOException e) {
                        System.out.println("Файл уншихад алдаа гарлаа!");
                }
        }

        // Захиалгыг файлд хадгалах
        public static void saveSeats() {
                try {
                        PrintWriter writer =
                                new PrintWriter(new FileWriter("seats.txt"));

                        for (int i = 0; i < 5; i++) {
                                for (int j = 0; j < 8; j++) {
                                        writer.print(seats[i][j] + " ");
                                }
                                writer.println();
                        }

                        writer.close();

                } catch (IOException e) {
                        System.out.println("Файл хадгалахад алдаа гарлаа!");
                }
        }
        public static void resetSeats() {
                for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 8; j++) {
                                seats[i][j] = false;
                        }
                }
                saveSeats();
                System.out.println("Суудлуудыг амжилттай сэргээв.");
        }

        public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);
                

                // Өмнөх захиалгыг сэргээх
                loadSeats();

                while (true) {

                        int freeSeats = 0;

                        // Суудлын зураг хэвлэх
                        System.out.println("\nСуудлын зураг:");

                        System.out.print(" ");
                        for (int j = 1; j <= 8; j++) {
                                System.out.print(j + " ");
                        }
                        System.out.println();

                        for (int i = 0; i < seats.length; i++) {

                                System.out.print((i + 1) + " ");

                                for (int j = 0; j < seats[i].length; j++) {

                                        if (seats[i][j]) {
                                                System.out.print("X ");
                                        } else {
                                                System.out.print("O ");
                                                freeSeats++;
                                        }
                                }

                                System.out.println();
                        }

                        System.out.println("Сул суудал: " + freeSeats);

                        // Суудлын дугаар авах
                        System.out.print("\nСуудал: ");

                        String seat = sc.nextLine().trim();
                          if (seat.equalsIgnoreCase("RESET")) {
                          resetSeats();
                          continue;
                }

                        if (seat.equals("0 0")) {
                                break;
                        }

                        String[] parts = seat.split("\\s+");

                        if (parts.length != 2) {
                                System.out.println("Суудлын дугаараа 2 3 хэлбэрээр оруулна уу!");
                                continue;
                        }

                        int row;
                        int column;

                        try {
                                row = Integer.parseInt(parts[0]) - 1;
                                column = Integer.parseInt(parts[1]) - 1;

                        } catch (NumberFormatException e) {
                                System.out.println("Зөвхөн тоо оруулна уу!");
                                continue;
                        }

                        // Суудлын дугаар шалгах
                        if (row >= 0 && row < 5 &&
                                column >= 0 && column < 8) {

                                if (seats[row][column]) {

                                        System.out.println("Энэ суудал захиалагдсан байна.");

                                } else {

                                        seats[row][column] = true;

                                        System.out.println("Захиаллаа.");
                                        saveSeats();
                                }

                        } else {

                                System.out.println("Суудлын дугаар буруу байна!");
                        }
                }

                saveSeats();

                System.out.println("Програм дууслаа.");

                sc.close();
        }
}