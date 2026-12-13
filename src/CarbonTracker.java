import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class CarbonTracker {
    private static final double ELECTRICITY_FACTOR = 0.40; // kg CO2 / kWh
    private static final double FUEL_FACTOR = 2.68;        // kg CO2 / liter
    private static final double DELIVERY_FACTOR = 0.21;    // kg CO2 / km

    private final List<EmissionRecord> records = new ArrayList<>();

    public EmissionRecord addRecord(String businessName, String month,
                                    double kwh, double liters, double km) {
        double elecCo2 = kwh * ELECTRICITY_FACTOR;
        double fuelCo2 = liters * FUEL_FACTOR;
        double deliveryCo2 = km * DELIVERY_FACTOR;

        EmissionRecord record = new EmissionRecord(
                businessName, month, elecCo2, fuelCo2, deliveryCo2);
        records.add(record);
        return record;
    }

    public List<EmissionRecord> getRecords() {
        return records;
    }


    public String getRecommendation(EmissionRecord record) {
        double elec = record.getElectricityCo2();
        double fuel = record.getFuelCo2();
        double delivery = record.getDeliveryCo2();

        if (elec >= fuel && elec >= delivery) {
            return "Electricity is the top emission source. Consider LED lighting and off-hours power timers.";
        } else if (fuel >= elec && fuel >= delivery) {
            return "Fuel is the top emission source. Optimize vehicle routes and regular engine maintenance.";
        } else {
            return "Deliveries are the top emission source. Consolidate supplier shipments to cut total kilometers.";
        }
    }
    public void saveToCsv(String filePath) throws IOException {
        File file = new File(filePath);
        boolean isNewFile = !file.exists();
        try (PrintWriter writer = new PrintWriter(new FileWriter(file, true))) {
            if (isNewFile) {
                writer.println("Business,Month,Electricity_CO2_kg,Fuel_CO2_kg,Delivery_CO2_kg,Total_CO2_kg");
            }
            for (EmissionRecord record : records) {
                writer.println(record.toCsvLine());
            }
        }
    }
}
