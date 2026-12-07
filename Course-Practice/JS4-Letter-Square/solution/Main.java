import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter a letter and a size:");
        Scanner input = new Scanner(System.in);
        if (!input.hasNext()) {
            return;
        }
        String letter = input.next();
        if (!input.hasNextInt()) {
            return;
        }
        int size = input.nextInt();

        System.out.println("For loops:");
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                System.out.print(letter);
            }
            System.out.println();
        }

        System.out.println("While loops:");
        int row = 0;
        while (row < size) {
            int column = 0;
            while (column < size) {
                System.out.print(letter);
                column++;
            }
            System.out.println();
            row++;
        }
    }
}
