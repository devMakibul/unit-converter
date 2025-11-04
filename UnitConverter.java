import java.util.Scanner;

public class UnitConverter {
    private static final double KM_TO_MILES = 0.621371;
    private static final double MILES_TO_KM = 1.60934;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unit Converter");
        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.print("Choose conversion (1 or 2): ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        if (choice == 1) {
            double miles = value * KM_TO_MILES;
            System.out.println(value + " kilometers = " + miles + " miles");
        } else if (choice == 2) {
            double kilometers = value * MILES_TO_KM;
            System.out.println(value + " miles = " + kilometers + " kilometers");
        } else {
            System.out.println("Invalid choice");
        }

        scanner.close(); // changed file
    }
}
