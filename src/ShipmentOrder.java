import java.util.Objects;
public abstract class ShipmentOrder implements SummaryPrintable {
    private String orderNumber;
    private String customerName;
    private int distanceKm;
    private double baseFee;
    private boolean insured;
    protected double lastCalculatedPrice;
    public ShipmentOrder(String orderNumber, String customerName, int distanceKm, double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();
        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }
    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty()) throw new IllegalArgumentException("Order number is empty");
        if (distanceKm <= 0) throw new IllegalArgumentException("Invalid distance");
    }
    private double applyInsurance(double price) {
        if (insured) {
            return price * 1.07; // +7%
        }
        return price;
    }
    private void printProcessingResult() {
        System.out.println("Processing " + getShipmentType() + " order #" + orderNumber + " completed.");
    }
    @Override
    public String buildSummaryLine() {
        return String.format("Order: %s | Client: %s | Type: %s | Final Price: %.2f PLN",
                orderNumber, customerName, getShipmentType(), lastCalculatedPrice);
    }
    protected void validateSpecificRules() {
    }
    protected double applyBusinessDiscount(double price) {
        return price;
        protected abstract double calculateBasePrice ();
        protected abstract double calculateAdditionalFee ();
        public abstract String getShipmentType ();
        protected int getDistanceKm () {
            return distanceKm;
        }
        protected double getBaseFee () {
            return baseFee;
        }
    }
}
