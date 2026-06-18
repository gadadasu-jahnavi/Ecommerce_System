import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Java E-Commerce");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        Customer customer = new Customer(name);

        ECommerceSystem system =
                new ECommerceSystem();

        system.startShopping(customer);
        sc.close();
    }
}