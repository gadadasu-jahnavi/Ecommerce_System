public class Order {

    private static int orderCounter = 1001;

    private int orderId;
    private double totalAmount;

    public Order(double totalAmount) {
        this.orderId = orderCounter++;
        this.totalAmount = totalAmount;
    }

    public void displayOrder() {

        System.out.println("\nOrder Placed Successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Amount Paid: ₹" + totalAmount);
    }
} 
    
