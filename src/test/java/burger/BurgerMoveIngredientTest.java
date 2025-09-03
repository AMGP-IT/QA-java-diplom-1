package burger;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BurgerMoveIngredientTest extends BurgerBaseTest{
    @Test
    public void testMoveIngredient() {
        burger.addIngredient(mockIngredientCheese);
        burger.addIngredient(mockIngredientCheeseSauce);

        burger.moveIngredient(0, 1);
        assertEquals(mockIngredientCheeseSauce, burger.ingredients.get(0));
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testMoveNonExistentIngredient() {
        burger.moveIngredient(0, 1);
    }
}
