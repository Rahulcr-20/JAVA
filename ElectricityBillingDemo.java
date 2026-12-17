class ElectricityConsumer {
    public static double pricePerUnit = 5.50;

    public int consumerNumber;
    public double unitsConsumed;

    public ElectricityConsumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    public static void setPricePerUnit(double newPrice) {
        pricePerUnit = newPrice;
    }

    public static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    public void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber
                + ", Units: " + unitsConsumed
                + ", Bill Amount: ₹" + calculateBill(unitsConsumed));
    }
}

public class ElectricityBillingDemo {
    public static void main(String[] args) {
        ElectricityConsumer consumer1 = new ElectricityConsumer(201, 120);
        ElectricityConsumer consumer2 = new ElectricityConsumer(202, 250);

        System.out.println("Bills at ₹5.50 per unit:");
        consumer1.displayBill();
        consumer2.displayBill();

        ElectricityConsumer.setPricePerUnit(6.25);

        System.out.println("\nBills after the price changes to ₹6.25 per unit:");
        consumer1.displayBill();
        consumer2.displayBill();

        System.out.println("\nBill for 100 units at the updated price: ₹"
                + ElectricityConsumer.calculateBill(100));
    }
}