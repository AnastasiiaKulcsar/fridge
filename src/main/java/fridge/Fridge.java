/*
 * Project and Training 1 - Computer Science, Berner Fachhochschule
 */

package fridge;

public class Fridge{
	
	private int numberOfDrinks;
	private double litersOfMilk;
	
	public Fridge(int numberOfDrinks, double litersOfMilk) {
		this.numberOfDrinks = numberOfDrinks;
		this.litersOfMilk = litersOfMilk;
	}
	
	public String takeADrink() {
		if (numberOfDrinks <= 0) {
			return "Not enough drinks!";
		}else {
			numberOfDrinks -= 1;
			return "Here is your drink.";
		}
	}
	public int getNumberOfDrinks() {
		return numberOfDrinks;
	}

	public double getLitersOfMilk() {
		return litersOfMilk;
	}

	public String takeMilk (double litersToTake) {
		if (litersOfMilk < litersToTake) {
			return "Not enough milk!";
		}else {
			numberOfDrinks -= 1;
			return "Here is your milk.";
		}
	
		}
	
	public void makeDrinks(int number) {
		int drinksMade = 0;	
for(int i = 0; i < number; i ++) {
	if (litersOfMilk >= 2) {
		litersOfMilk -= 2;
		numberOfDrinks ++;
		drinksMade++;
	}else{
		break;
	}
	}
if (drinksMade < number) {
	System.out.println("Not enough milk to make all drinks. Made" + drinksMade + " drinks.");
}		
	}

	
	public void fillMilk(double litersToAdd) {
		litersOfMilk += litersToAdd;
	
	}
	public void fillDrinks(int numberToAdd) {

	numberOfDrinks += numberToAdd;
}
}

