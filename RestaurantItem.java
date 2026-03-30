 public class RestaurantItem {

    
    protected String itemName;
    protected double price;

    
    public RestaurantItem(String itemName, double price) {
        this.itemName = itemName;   
        this.price    = price;
    }

    
    public void prepare() {
        System.out.println("Preparing restaurant item: " + itemName);
    }

    
    public void serve() {
        System.out.println("Serving restaurant item: " + itemName + " at price Rs." + price);
    }

    
    public void display() {
        System.out.println("===== RestaurantItem Details =====");
        System.out.println("Item Name : " + itemName);
        System.out.println("Price     : Rs." + price);
    }

    @Override
    public String toString() {
        return "RestaurantItem [itemName=" + itemName + ", price=Rs." + price + "]";
    }
}