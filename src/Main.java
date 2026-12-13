import java.io.IOException;
import java.util.Scanner;

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    CarbonTracker tracker = new CarbonTracker();

    System.out.println("=== SMALL-BUSINESS CARBON FOOTPRINT TRACKER ===");

    System.out.print("Business name: ");
    String name = scanner.nextLine();

    System.out.print("Month (e.g. 2026-12): ");
    String month = scanner.nextLine();

    System.out.print("Electricity usage (kWh): ");
    double kwh = scanner.nextDouble();

    System.out.print("Fuel usage (liters): ");
    double liters = scanner.nextDouble();

    System.out.print("Delivery distance (km): ");
    double km = scanner.nextDouble();

    // Създаваме записа и изчисляваме CO2
    EmissionRecord record = tracker.addRecord(name, month, kwh, liters, km);

    System.out.println("\n--- MONTHLY REPORT ---");
    System.out.println("Business: " + record.getBusinessName());
    System.out.println("Month: " + record.getMonth());
    System.out.printf("Total CO2: %.2f kg%n", record.getTotalCo2());
    System.out.println("Tip: " + tracker.getRecommendation(record));

    // Записваме резултата в CSV файл
    try {
        tracker.saveToCsv("emissions_report.csv");
        System.out.println("\nSaved to emissions_report.csv");
    } catch (IOException e) {
        System.out.println("Error saving file: " + e.getMessage());
    }

    scanner.close();
}