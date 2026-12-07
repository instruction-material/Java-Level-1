import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double total = 0;

        while (input.hasNextDouble()) {
            double price = input.nextDouble();
            if (price == 0) {
                break;
            }
            total += price;
        }

        System.out.printf("Your total is $%.2f%n", total);
    }
}
