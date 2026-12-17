class StoreProduct {
    public static double taxPercentage;

    public int productId;
    public String name;
    public double price;

    static {
        taxPercentage = 18.0;
        System.out.println("Inventory system loaded. Tax rate: " + taxPercentage + "%");
    }

    public StoreProduct(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public static void setTaxPercentage(double newTaxPercentage) {
        taxPercentage = newTaxPercentage;
    }

    public static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId
                + ", Name: " + name
                + ", Price before tax: ₹" + price
                + ", Final price: ₹" + calculateFinalPrice(price));
    }
}

public class InventoryDemo {
    public static void main(String[] args) {
        StoreProduct product1 = new StoreProduct(101, "Notebook", 100);
        StoreProduct product2 = new StoreProduct(102, "Backpack", 800);
        StoreProduct product3 = new StoreProduct(103, "Pen Set", 150);

        System.out.println("\nPrices with 18% tax:");
        product1.displayDetails();
        product2.displayDetails();
        product3.displayDetails();

        StoreProduct.setTaxPercentage(12.0);

        System.out.println("\nPrices after tax changes to 12%:");
        product1.displayDetails();
        product2.displayDetails();
        product3.displayDetails();

        System.out.println("\nFinal price for ₹500 at the current tax rate: ₹"
                + StoreProduct.calculateFinalPrice(500));
    }
}