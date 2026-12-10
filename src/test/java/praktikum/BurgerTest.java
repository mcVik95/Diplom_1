
package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BurgerTest {

    @Test
    public void setBunsSetsBun() {
        Burger burger = new Burger();
        Bun bun = new Bun("black bun", 100f);

        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredientAddsIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(
                IngredientType.SAUCE, "hot sauce", 100f
        );

        burger.addIngredient(ingredient);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void addIngredientAddsCorrectIngredient() {
        Burger burger = new Burger();
        Ingredient ingredient = new Ingredient(
                IngredientType.SAUCE, "hot sauce", 100f
        );

        burger.addIngredient(ingredient);

        assertSame(ingredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientRemovesIngredientAtIndex() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(
                IngredientType.SAUCE, "sauce", 10f
        );
        Ingredient second = new Ingredient(
                IngredientType.FILLING, "filling", 20f
        );

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientKeepsRemainingIngredient() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(
                IngredientType.SAUCE, "sauce", 10f
        );
        Ingredient second = new Ingredient(
                IngredientType.FILLING, "filling", 20f
        );

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.removeIngredient(0);

        assertSame(second, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientMovesFirstIngredientToLastPosition() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(
                IngredientType.SAUCE, "first", 10f
        );
        Ingredient second = new Ingredient(
                IngredientType.FILLING, "second", 20f
        );
        Ingredient third = new Ingredient(
                IngredientType.SAUCE, "third", 30f
        );

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);
        burger.moveIngredient(0, 2);

        assertSame(first, burger.ingredients.get(2));
    }

    @Test
    public void moveIngredientKeepsSecondIngredientAtFirstPosition() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(
                IngredientType.SAUCE, "first", 10f
        );
        Ingredient second = new Ingredient(
                IngredientType.FILLING, "second", 20f
        );
        Ingredient third = new Ingredient(
                IngredientType.SAUCE, "third", 30f
        );

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);
        burger.moveIngredient(0, 2);

        assertSame(second, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientKeepsThirdIngredientAtSecondPosition() {
        Burger burger = new Burger();
        Ingredient first = new Ingredient(
                IngredientType.SAUCE, "first", 10f
        );
        Ingredient second = new Ingredient(
                IngredientType.FILLING, "second", 20f
        );
        Ingredient third = new Ingredient(
                IngredientType.SAUCE, "third", 30f
        );

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);
        burger.moveIngredient(0, 2);

        assertSame(third, burger.ingredients.get(1));
    }

    @Test
    public void getPriceCalculatesBunsAndIngredients() {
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
    public void getReceiptFormatsBunAndIngredientLines() {
        Burger burger = createBurgerWithIngredients();

        String nl = System.lineSeparator();
        String expected = "(==== black bun ====)" + nl
                + "= sauce hot sauce =" + nl
                + "= filling cutlet =" + nl
                + "(==== black bun ====)" + nl
                + nl + String.format("Price: %f", 325f) + nl;

        assertEquals(expected, burger.getReceipt());
    }

    @Test
    public void getReceiptWithoutIngredientsPrintsBun() {
        Burger burger = createBurgerWithoutIngredients();

        assertTrue(burger.getReceipt().contains("(==== white bun ====)"));
    }

    @Test
    public void getReceiptWithoutIngredientsPrintsPrice() {
        Burger burger = createBurgerWithoutIngredients();

        assertTrue(burger.getReceipt().contains(
                String.format("Price: %f", 400f)
        ));
    }

    private Burger createBurgerWithIngredients() {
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

        return burger;
    }

    private Burger createBurgerWithoutIngredients() {
        Burger burger = new Burger();
        Bun bun = mock(Bun.class);

        when(bun.getName()).thenReturn("white bun");
        when(bun.getPrice()).thenReturn(200f);

        burger.setBuns(bun);

        return burger;
    }
}