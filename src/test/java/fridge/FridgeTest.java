/*
 * Project and Training 1 - Computer Science, Berner Fachhochschule
 */

package fridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

//CHECKSTYLE:OFF MagicNumber
class FridgeTest {

    private final Fridge fridge = new Fridge(10, 2.0);

    @Test
    void testFillMilk() {
        double milkBefore = fridge.getLitersOfMilk();
        fridge.fillMilk(1.0);
        assertEquals(milkBefore + 1.0, fridge.getLitersOfMilk());
    }

    @Test
    void testFillDrinks() {
        int drinksBefore = fridge.getNumberOfDrinks();
        fridge.fillDrinks(5);
        assertEquals(drinksBefore + 5, fridge.getNumberOfDrinks());
    }

    @Test
    void testTakeDrinksNotEnough() {
        int drinksBefore = fridge.getNumberOfDrinks();
        String res = "";
        for (int i = 0; i < drinksBefore + 1; i++) {
            res = fridge.takeADrink();
        }
        assertEquals("Not enough drinks!", res);

    }

    @Test
    void testTakeMilkNotEnough() {
        double milkBefore = fridge.getLitersOfMilk();
        assertEquals("Not enough milk!", fridge.takeMilk(milkBefore + 0.4));
    }

    @Test
    void testMakeDrinks() {
        int drinksBefore = fridge.getNumberOfDrinks();
        double milkBefore = fridge.getLitersOfMilk();
        int numberOfDrinks = 2;
        if (milkBefore < numberOfDrinks * 2) {
            fridge.fillMilk(numberOfDrinks * 2);
        }
        milkBefore = fridge.getLitersOfMilk();
        fridge.makeDrinks(numberOfDrinks);
        assertEquals(drinksBefore + numberOfDrinks, fridge.getNumberOfDrinks());
        assertEquals(milkBefore - numberOfDrinks * 2, fridge.getLitersOfMilk());
    }

    @Test
    void testTakeDrinks() {
        int drinksBefore = fridge.getNumberOfDrinks();
        if (drinksBefore < 1) {
            fridge.fillDrinks(5);
        }
        assertEquals("Here is your drink.", fridge.takeADrink());
    }

    @Test
    void testTakeMilk() {
        double milkBefore = fridge.getLitersOfMilk();
        assertEquals("Here is your milk.", fridge.takeMilk(milkBefore - 0.4));

    }

}
