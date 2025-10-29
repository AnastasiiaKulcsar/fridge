package fridge;

public class Main {
    public static void main(String[] args) {
        // Create a fridge object
        Fridge myFridge = new Fridge(5, 10.0); // 5 drinks, 10 liters of milk
        
        // Test taking a drink
        System.out.println(myFridge.takeADrink()); // Output: "Here is your drink."
        System.out.println(myFridge.takeADrink()); // Output: "Here is your drink."
        
        // Test taking milk
        System.out.println(myFridge.takeMilk(3.0)); // Output: "Here is your milk."
        System.out.println(myFridge.takeMilk(8.0)); // Output: "Not enough milk!"
        
        // Test making drinks
        myFridge.makeDrinks(3); // Should use milk to make drinks
        //System.out.println("Drinks: " + myFridge.numberOfDrinks + ", Milk: " + myFridge.litersOfMilk);
        
        // Fill the fridge with milk and drinks
        myFridge.fillMilk(5.0); // Add 5 liters of milk
        myFridge.fillDrinks(2); // Add 2 drinks
        //SSystem.out.println("Drinks: " + myFridge.numberOfDrinks + ", Milk: " + myFridge.litersOfMilk);
    }
}
