import java.util.Scanner;

public class SequenceGenerator {

    public static void arithmeticSequence(double first, double difference, int terms) {
        double sum = 0;

        System.out.print("Arithmetic Sequence: ");

        for (int i = 0; i < terms; i++) {
            double term = first + (i * difference);
            System.out.print(term + " ");
            sum += term;
        }

        System.out.println("\nSum: " + sum);
    }

    public static void geometricSequence(double first, double ratio, int terms) {
        double product = 1;

        System.out.print("Geometric Sequence: ");

        for (int i = 0; i < terms; i++) {
            double term = first * Math.pow(ratio, i);
            System.out.print(term + " ");
            product *= term;
        }

        System.out.println("\nProduct: " + product);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Sequence Generator ===");
        System.out.println("1. Arithmetic Sequence");
        System.out.println("2. Geometric Sequence");
        System.out.print("Choose an option (1 or 2): ");

        int choice = scanner.nextInt();

        System.out.print("Enter the first term: ");
        double first = scanner.nextDouble();

        System.out.print("Enter the number of terms: ");
        int terms = scanner.nextInt();

        if (terms <= 0) {
            System.out.println("Error: Number of terms must be greater than 0.");
            scanner.close();
            return;
        }

        switch (choice) {
            case 1:
                System.out.print("Enter the common difference: ");
                double difference = scanner.nextDouble();
                arithmeticSequence(first, difference, terms);
                break;

            case 2:
                System.out.print("Enter the common ratio: ");
                double ratio = scanner.nextDouble();
                geometricSequence(first, ratio, terms);
                break;

            default:
                System.out.println("Invalid choice. Please select 1 or 2.");
        }

        scanner.close();
    }
}
