public class Delivery {
    private int deliveryID;
    private String driverName;
    private Order order;
    private String status;

    public Delivery(int deliveryID, String driverName, Order order, String status) {
        this.deliveryID = deliveryID;
        this.driverName = driverName;
        this.order = order;
        this.status = status;
    }

    public String toString() {
        return "Delivery #" + deliveryID +
                " | Driver: " + driverName +
                " | Customer: " + order.getCustomerName() +
                " | Status: " + status;
    }
}
