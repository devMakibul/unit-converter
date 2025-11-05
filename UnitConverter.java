import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unit Converter");
        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.println("3. Celsius to Fahrenheit");
        System.out.println("4. Fahrenheit to Celsius");
        System.out.println("5. Kilograms to Pounds");
        System.out.println("6. Pounds to Kilograms");
        System.out.print("Choose conversion (1, 2, 3, 4, 5, or 6): ");
        int choice = scanner.nextInt();

        System.out.print("Enter value: ");
        double value = scanner.nextDouble();

        if (choice == 1) {
            double miles = value * 0.621371;
            System.out.println(value + " kilometers = " + miles + " miles");
        } else if (choice == 2) {
            double kilometers = value * 1.60934;
            System.out.println(value + " miles = " + kilometers + " kilometers");
        } else if (choice == 3) {
            double fahrenheit = (value * 9 / 5) + 32;
            System.out.println(value + " Celsius = " + fahrenheit + " Fahrenheit");
        } else if (choice == 4) {
            double celsius = (value - 32) * 5 / 9;
            System.out.println(value + " Fahrenheit = " + celsius + " Celsius");
        } else if (choice == 5) { // Kilograms to Pounds conversion
            double pounds = value * 2.20462;
            System.out.println(value + " kilograms = " + pounds + " pounds");
        } else if (choice == 6) { // Pounds to Kilograms conversion
            double kilograms = value * 0.453592;
            System.out.println(value + " pounds = " + kilograms + " kilograms");
        } else {
            System.out.println("Invalid choice");
        }

        scanner.close();
    }
}
