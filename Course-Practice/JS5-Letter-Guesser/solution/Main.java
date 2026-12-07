import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random(12345);
        char secret = (char) ('a' + random.nextInt(26));
        Scanner input = new Scanner(System.in);
        int attempts = 0;

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.length() != 1) {
                continue;
            }
            char guess = line.charAt(0);
            if (guess < 'a' || guess > 'z') {
                continue;
            }

            attempts++;
            if (guess == secret) {
                System.out.println("Correct. Attempts used: " + attempts);
                return;
            }
            System.out.println("Try again.");
        }
        System.out.println("No match. Attempts used: " + attempts);
    }
}
