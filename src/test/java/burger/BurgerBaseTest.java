package burger;

import org.junit.Before;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import praktikum.*;

import static dataTest.dataBurger.*;
import static org.mockito.Mockito.*;

public class BurgerBaseTest {

    @Mock
    protected Bun mockBun;

    @Mock
    protected static Ingredient mockIngredientCheese;

    @Mock
    protected static Ingredient mockIngredientCheeseSauce;

    @InjectMocks
    protected  Burger burger;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);

        when(mockBun.getPrice()).thenReturn(50.0f);
        when(mockBun.getName()).thenReturn(BUN_NAME);

        when(mockIngredientCheese.getPrice()).thenReturn(30.0f);
        when(mockIngredientCheese.getName()).thenReturn(INGREDIENT_NAME_CHEESE);
        when(mockIngredientCheese.getType()).thenReturn(IngredientType.FILLING);

        when(mockIngredientCheeseSauce.getPrice()).thenReturn(10.0f);
        when(mockIngredientCheeseSauce.getName()).thenReturn(INGREDIENT_NAME_CHEESE_SAUCE);
        when(mockIngredientCheeseSauce.getType()).thenReturn(IngredientType.SAUCE);


    }
}