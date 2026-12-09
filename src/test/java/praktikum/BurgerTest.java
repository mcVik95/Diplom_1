package praktikum;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import static org.junit.Assert.assertEquals;

public class BurgerTest {

    @Test
    public void setBuns_setsBun() {
        Burger burger = new Burger();
        Bun bun = new Bun("black bun", 100f);
        burger.setBuns(bun);
        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredient_addsIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "hot sauce", 100f);
        burger.addIngredient(ingredient);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredient_removesIngredientAtIndex() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(IngredientType.SAUCE, "sauce", 10f);
        Ingredient second = new Ingredient(IngredientType.FILLING, "filling", 20f);
        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertSame(second, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredient_movesIngredientToNewIndex() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(IngredientType.SAUCE, "first", 10f);
        Ingredient second = new Ingredient(IngredientType.FILLING, "second", 20f);
        Ingredient third = new Ingredient(IngredientType.SAUCE, "third", 30f);
        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);
        burger.moveIngredient(0, 2);
        assertSame(second, burger.ingredients.get(0));
        assertSame(third, burger.ingredients.get(1));
        assertSame(first, burger.ingredients.get(2));
    }

    @Test
    public void getPrice_calculatesBunsAndIngredients() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getPrice()).thenReturn(75f);
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);
        assertEquals(325f, burger.getPrice(), 0.001f);
    }

    @Test
    public void getReceipt_formatsBunAndIngredientLines() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);
        Ingredient sauce = mock(Ingredient.class);
        Ingredient filling = mock(Ingredient.class);
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(100f);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(50f);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(75f);
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String nl = System.lineSeparator();
        String expected = "(==== black bun ====)" + nl
                + "= sauce hot sauce =" + nl
                + "= filling cutlet =" + nl
                + "(==== black bun ====)" + nl
                + nl + String.format("Price: %f", 325f) + nl;
        assertEquals(expected, burger.getReceipt());
    }

    @Test
    public void getReceipt_withoutIngredients_printsBunAndPrice() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);
        when(bun.getName()).thenReturn("white bun");
        when(bun.getPrice()).thenReturn(200f);
        burger.setBuns(bun);
        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("(==== white bun ====)"));
        assertTrue(receipt.contains(String.format("Price: %f", 400f)));
    }
}
