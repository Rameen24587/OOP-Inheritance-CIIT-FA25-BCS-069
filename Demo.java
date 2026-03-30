public class Demo {
 
    public static void main(String[] args) {
 
        System.out.println("============================================================= ");
        System.out.println("                   OOP Lab Task 2                             ");
        System.out.println("               FA25-BCS-069 RAMEEN ZAHID                      ");
        System.out.println("=============================================================\n");
 
        
        System.out.println("##################  BASE CLASS: RestaurantItem  ##################\n");
 
        RestaurantItem item = new RestaurantItem("Chicken Sandwich", 350.00);
 
        item.display();
        System.out.println();
 
        System.out.println("toString() -> " + item.toString());
        System.out.println();
 
        item.prepare();
        item.serve();
 
        System.out.println("\n-----------------------------------------------------------\n");
 
        
        System.out.println("###############  INTERMEDIATE CLASS: Meal  ###############\n");
 
        Meal meal = new Meal("Grilled Chicken Platter", 850.00, 620, "Medium");
 
        meal.display();
        System.out.println();
 
        System.out.println("toString() -> " + meal.toString());
        System.out.println();
 
        meal.prepare();
        System.out.println();
        meal.serve();
 
        System.out.println("\n-----------------------------------------------------------\n");
 
        
        System.out.println("################  DERIVED CLASS: Dessert  ################\n");
 
        Dessert dessert = new Dessert("Chocolate Lava Cake", 450.00, 380, "None", 9, true);
 
        dessert.display();
        System.out.println();
 
        System.out.println("toString() -> " + dessert.toString());
        System.out.println();
 
        dessert.prepare();
        System.out.println();
        dessert.serve();
 
        System.out.println("\n============================================================");
        System.out.println("   Inheritance + Method Overriding + Constructor Chaining   ");
        System.out.println("   successfully demonstrated!                                ");
        System.out.println("============================================================");
    }
}