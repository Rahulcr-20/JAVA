class CustomerCart {
    public static int totalProducts = 0;
    public int productsInCart = 0;

    public void addProduct(int quantity) {
        productsInCart += quantity;
        totalProducts += quantity;
    }

    public void displayCart() {
        System.out.println("Products in this cart: " + productsInCart);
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