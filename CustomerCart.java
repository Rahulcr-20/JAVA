class CustomerCart {
    public static int totalProducts = 0;
    public int productsInCart = 0;

    public void addProduct(int quantity) {
        productsInCart += quantity;
        totalProducts += quantity;
    }

    public void displayCart() {
        System.out.println("Products in this cart: " + productsInCart);Q6. Electricity Billing System
An electricity board maintains a common price per unit of electricity consumed. Initially, the price is ₹5.50 per unit. Every consumer has an individual consumer number and electricity consumption in units. The electricity board may revise the price per unit, and the revised price must be applicable to all consumers. The system must also provide a facility to calculate the bill amount for any given number of units without creating a consumer object.
Write a Java program to implement this billing system. Create multiple consumer objects, modify the electricity rate, and demonstrate the updated bill calculations.

    }

    public static void displayTotalProducts() {
        System.out.println("Total products across all carts: " + totalProducts);
    }
}

public class ShoppingCartDemo {
    public static void main(String[] args) {
        CustomerCart cart1 = new CustomerCart();
        CustomerCart cart2 = new CustomerCart();
        CustomerCart cart3 = new CustomerCart();

        cart1.addProduct(2);
        cart2.addProduct(3);
        cart3.addProduct(1);

        cart1.displayCart();
        cart2.displayCart();
        cart3.displayCart();

        CustomerCart.displayTotalProducts();
    }
}