import java.util.ArrayList;

public class Cart {

    private ArrayList<Product> cartItems = new ArrayList<>();

    public void addProduct(Product product) {
        cartItems.add(product);
        System.out.println(product.getName() + " added to cart.");
    }

    public void viewCart() {

        if(cartItems.isEmpty()) {
            System.out.println("Cart is Empty!");
            return;
        }

        double total = 0;

        System.out.println("\nCart Items:");

        for(Product p : cartItems) {
            p.displayProduct();
            total += p.getPrice();
        }

        System.out.println("Total: ₹" + total);
    }

    public double calculateTotal() {

        double total = 0;

        for(Product p : cartItems) {
            total += p.getPrice();
        }

        return total;
    }

    public void clearCart() {
        cartItems.clear();
    }

    public ArrayList<Product> getCartItems() {
        return cartItems;
    }
}