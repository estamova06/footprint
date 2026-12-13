public class EmissionRecord {
    private final String businessName;
    private final String month;
    private final double electricityCo2;
    private final double fuelCo2;
    private final double deliveryCo2;

    public EmissionRecord(String businessName, String month,
                          double electricityCo2, double fuelCo2, double deliveryCo2) {
        this.businessName = businessName;
        this.month = month;
        this.electricityCo2 = electricityCo2;
        this.fuelCo2 = fuelCo2;
        this.deliveryCo2 = deliveryCo2;
    }

    public String getBusinessName() {
        return businessName;
    }
    public String getMonth() {
        return month;
    }
    public double getElectricityCo2() {
        return electricityCo2;
    }
    public double getFuelCo2() {
        return fuelCo2;
    }
    public double getDeliveryCo2() {
        return deliveryCo2;
    }
    public double getTotalCo2() {
        return electricityCo2 + fuelCo2 + deliveryCo2;
    }
    public String toCsvLine() {
        return String.format("%s,%s,%.2f,%.2f,%.2f,%.2f",
                businessName, month, electricityCo2, fuelCo2, deliveryCo2, getTotalCo2());
    }
}
