public class Meal extends RestaurantItem {
   
       protected int calories;
       protected String spiceLevel;

public Meal(String itemName, double price, int calories, String spiceLevel) {
        
        super(itemName, price);          
        this.calories   = calories;
        this.spiceLevel = spiceLevel;
    }
 
   
    @Override
    public void prepare() {
        super.prepare();                 
        System.out.println("Preparing Meal with " + calories + " calories, spice level: " + spiceLevel);
    }
 
    
    @Override
    public void serve() {
        super.serve();
        System.out.println("Meal served with spice level: " + spiceLevel);
    }
 
    
    @Override
    public void display() {
        super.display();                 // calling parent display()
        System.out.println("--- Meal Extra Details ---");
        System.out.println("Calories    : " + calories + " kcal");
        System.out.println("Spice Level : " + spiceLevel);
    }
 
    
    @Override
    public String toString() {
        return super.toString() +
               " | Meal [calories=" + calories + ", spiceLevel=" + spiceLevel + "]";
    }
}