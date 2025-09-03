package burger;

import org.junit.Test;

import static org.junit.Assert.*;

public class BurgerAddAndRemoveIngredientTest extends BurgerBaseTest{

    @Test
    public void testAddIngredient() {
        burger.addIngredient(mockIngredientCheese);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testAddMultipleIngredients() {
        burger.addIngredient(mockIngredientCheese);
        burger.addIngredient(mockIngredientCheeseSauce);
        assertEquals(2, burger.ingredients.size());
    }

    @Test
    public void testRemoveIngredient() {
        burger.addIngredient(mockIngredientCheese);
        burger.addIngredient(mockIngredientCheeseSauce);

        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveNonExistentIngredient() {
        burger.removeIngredient(0);
    }
}
