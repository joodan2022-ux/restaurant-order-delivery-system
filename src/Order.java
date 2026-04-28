public class Order {
    private int orderID;
    private String customerName;
    private MenuItem item;
    private String status;

    public Order(int orderID, String customerName, MenuItem item) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.item = item;
        this.status = "Pending";
    }

    public int getOrderID() {
        return orderID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public MenuItem getItem() {
        return item;
    }

    public double getTotalPrice() {
        return item.getPrice();
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "Order #" + orderID + " | " + item.getName() +
                " for " + customerName + " (" + item.getPrice() + " SAR)" +
                " | Status: " + status;
    }
}
