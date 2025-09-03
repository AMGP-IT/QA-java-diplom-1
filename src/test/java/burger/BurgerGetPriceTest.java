package burger;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static dataTest.dataBurger.*;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BurgerGetPriceTest extends BurgerBaseTest{
    private final String[] ingredientList;
    private final float expectedPrice;

    public BurgerGetPriceTest(String[] ingredientList, float expectedPrice) {
        this.ingredientList = ingredientList;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Тестовые данные: список - {0.S}, цена - {1}")
    public static Object[][] getTextData() {
        return new Object[][] {
                {new String[0], 100.0f},
                {new String[]{INGREDIENT_NAME_CHEESE}, 130.0f},
                {new String[]{INGREDIENT_NAME_CHEESE_SAUCE}, 110.0f},
                {new String[]{INGREDIENT_NAME_CHEESE_SAUCE, INGREDIENT_NAME_CHEESE}, 140.0f},
        };
    }

    @Test
    public void testGetPrice() {
        for (String ingredient : ingredientList) {
            if (ingredient.equals(INGREDIENT_NAME_CHEESE)){
                burger.addIngredient(mockIngredientCheese);
            } else if(ingredient.equals(INGREDIENT_NAME_CHEESE_SAUCE)){
                burger.addIngredient(mockIngredientCheeseSauce);
            }
        }
        assertEquals(expectedPrice, burger.getPrice(), 0.001);
    }
}
