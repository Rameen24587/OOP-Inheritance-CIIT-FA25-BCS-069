public class Dessert extends Meal {
 
    
    protected int sweetnessLevel;   
    protected boolean isColdServed;
 
   
    public Dessert(String itemName, double price, int calories, String spiceLevel,int sweetnessLevel, boolean isColdServed) {
        
        super(itemName, price, calories, spiceLevel);   
        this.sweetnessLevel = sweetnessLevel;
        this.isColdServed   = isColdServed;
    }
 
    
    @Override
    public void prepare() {
        super.prepare();                
        System.out.println("Preparing Dessert with sweetness level " + sweetnessLevel +
                           (isColdServed ? " — will be served cold." : " — will be served warm."));
    }
 
    
    @Override
    public void serve() {
        super.serve();
        System.out.println("Dessert served " + (isColdServed ? "cold" : "warm") +
                           " with sweetness level: " + sweetnessLevel);
    }
 
    
    @Override
    public void display() {
        super.display();                 
        System.out.println("--- Dessert Extra Details ---");
        System.out.println("Sweetness Level : " + sweetnessLevel + "/10");
        System.out.println("Cold Served     : " + (isColdServed ? "Yes" : "No"));
    }
 
    
    @Override
    public String toString() {
        return super.toString() +
               " | Dessert [sweetnessLevel=" + sweetnessLevel +
               ", isColdServed=" + isColdServed + "]";
    }
}
 