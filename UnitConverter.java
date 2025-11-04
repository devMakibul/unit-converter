import java.util.Scanner;

public class UnitConverter {
    private static final double KM_TO_MILES = 0.621371;
    private static final double MILES_TO_KM = 1.60934;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unit Converter");
        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.println("3. Celsius to Fahrenheit");
        System.out.println("4. Fahrenheit to Celsius");
        System.out.print("Choose conversion (1, 2, 3, or 4): ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        if (choice == 1) {
            double miles = value * KM_TO_MILES;
            System.out.println(value + " kilometers = " + miles + " miles");
        } else if (choice == 2) {
            double kilometers = value * MILES_TO_KM;
            System.out.println(value + " miles = " + kilometers + " kilometers");
        } else if (choice == 3) {
            double fahrenheit = (value * 9 / 5) + 32;
            System.out.println(value + " Celsius = " + fahrenheit + " Fahrenheit");
        } else if (choice == 4) {
            double celsius = (value - 32) * 5 / 9;
            System.out.println(value + " Fahrenheit = " + celsius + " Celsius");
        } else {
            System.out.println("Invalid choice");
        }

        scanner.close();
    }
}
