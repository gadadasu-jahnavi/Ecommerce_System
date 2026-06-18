import java.util.ArrayList;
import java.util.Scanner;

class ECommerceSystem {

    private ArrayList<Product> products = new ArrayList<>();

    public ECommerceSystem() {

        products.add(new Product(1,"Laptop",50000));
        products.add(new Product(2,"Mobile",25000));
        products.add(new Product(3,"Headphones",2000));
        products.add(new Product(4,"Keyboard",1500));
        products.add(new Product(5,"Mouse",800));
    }

    public void displayProducts() {

        System.out.println("\nAvailable Products");

        for(Product p : products) {
            p.displayProduct();
        }
    }

    public Product findProduct(int id) {

        for(Product p : products) {
            if(p.getId() == id)
                return p;
        }

        return null;
    }

    public void startShopping(Customer customer) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== E-Commerce Menu =====");
            System.out.println("1. View Products");
            System.out.println("2. Add To Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    displayProducts();
                    break;

                case 2:

                    displayProducts();

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    Product product = findProduct(id);

                    if(product != null) {
                        customer.getCart().addProduct(product);
                    }
                    else {
                        System.out.println("Invalid Product!");
                    }

                    break;

                case 3:
                    customer.getCart().viewCart();
                    break;

                case 4:

                    double total =
                            customer.getCart().calculateTotal();

                    if(total == 0) {
                        System.out.println("Cart Empty!");
                    }
                    else {

                        Order order =
                                new Order(total);

                        order.displayOrder();

                        customer.getCart().clearCart();
                    }

                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
