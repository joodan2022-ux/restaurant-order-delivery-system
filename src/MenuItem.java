public class MenuItem {
    private String name;
    private double price;
    private String category;

    public MenuItem() {
        this.name = "Unknown";
        this.price = 0.0;
        this.category = "Unknown";
    }

    public MenuItem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String toString() {
        return name + " (" + category + ") - " + price + " SAR";
    }
}
