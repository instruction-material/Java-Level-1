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
        // TODO: Use two for loops to print size rows of size letters.

        System.out.println("While loops:");
        // TODO: Print the same square using two while loops.
        // Reset the column counter at the start of each row.
    }
}
