package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("RecipeBook Test")
@Execution(value = ExecutionMode.CONCURRENT)
public class RecipeBookTest {

    private RecipeBook recipeBook;
    private Recipe recipe1;
    private Recipe recipe2;

   
    @BeforeAll
    static void initAll() {
        System.out.println("BeforeAll RecipeBook tests starting ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("AfterAll RecipeBook tests finished ");
    }

    @BeforeEach
    void setUp() throws RecipeException {
        recipeBook = new RecipeBook();

        recipe1 = new Recipe();
        recipe1.setName("Espresso");
        recipe1.setPrice("150");
        recipe1.setAmtCoffee("3");
        recipe1.setAmtMilk("0");
        recipe1.setAmtSugar("1");
        recipe1.setAmtChocolate("0");

        recipe2 = new Recipe();
        recipe2.setName("Latte");
        recipe2.setPrice("200");
        recipe2.setAmtCoffee("2");
        recipe2.setAmtMilk("3");
        recipe2.setAmtSugar("1");
        recipe2.setAmtChocolate("0");

        System.out.println("BeforeEach RecipeBook and recipes created");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach RecipeBook test finished");
    }

   

    private Recipe makeRecipe(String name) throws RecipeException {
        Recipe r = new Recipe();
        r.setName(name);
        r.setPrice("100");
        r.setAmtCoffee("1");
        r.setAmtMilk("1");
        r.setAmtSugar("1");
        r.setAmtChocolate("1");
        return r;
    }

    
    @Test
    @DisplayName("GetRecipes: returns an array of size 4 for an empty book")
    void testGetRecipesReturnsArray() {
        Recipe[] recipes = recipeBook.getRecipes();
        assertNotNull(recipes, "Recipe array must not be null");
        assertEquals(4, recipes.length, "RecipeBook should hold exactly 4 slots");
    }

    @Test
    @DisplayName("GetRecipes: all slots are null in an empty book")
    void testGetRecipesAllNullInitially() {
        Recipe[] recipes = recipeBook.getRecipes();
        for (Recipe r : recipes) {
            assertNull(r, "Empty slot must be null");
        }
    }

   
    @Test
    @DisplayName("AddRecipe: adding a new recipe returns true")
    void testAddRecipeSuccess() {
        boolean added = recipeBook.addRecipe(recipe1);
        assertTrue(added, "Adding a new recipe should return true");
        assertNotNull(recipeBook.getRecipes()[0], "First slot must be filled");
    }

    @Test
    @DisplayName("AddRecipe: adding a duplicate recipe returns false")
    void testAddRecipeDuplicate() {
        recipeBook.addRecipe(recipe1);
        boolean addedAgain = recipeBook.addRecipe(recipe1);
        assertFalse(addedAgain, "Adding a duplicate recipe must return false");
    }

    @Test
    @DisplayName("AddRecipe: book can hold exactly 4 recipes")
    void testAddRecipeFillBook() throws RecipeException {
        assertTrue(recipeBook.addRecipe(makeRecipe("A")));
        assertTrue(recipeBook.addRecipe(makeRecipe("B")));
        assertTrue(recipeBook.addRecipe(makeRecipe("C")));
        assertTrue(recipeBook.addRecipe(makeRecipe("D")));
        
        assertFalse(recipeBook.addRecipe(makeRecipe("E")),
                "5th recipe cannot be added when book is full");
    }

    @ParameterizedTest
    @DisplayName("AddRecipe (parameterized): unique recipe names are added successfully")
    @ValueSource(strings = {"Mocha", "Cappuccino", "Americano"})
    void testAddRecipeParameterized(String name) throws RecipeException {
        Recipe r = makeRecipe(name);
        assertTrue(recipeBook.addRecipe(r), name + " should be added successfully");
    }



    @Test
    @DisplayName("DeleteRecipe: deleting an existing recipe returns its name")
    void testDeleteRecipeSuccess() {
        recipeBook.addRecipe(recipe1);
        String deleted = recipeBook.deleteRecipe(0);
        assertEquals("Espresso", deleted, "Deleted recipe name must match");
        assertNotNull(recipeBook.getRecipes()[0],
                "Slot must contain an empty Recipe after deletion (not null)");
    }

    @Test
    @DisplayName("DeleteRecipe: deleting an empty slot returns null")
    void testDeleteRecipeEmptySlot() {
        String result = recipeBook.deleteRecipe(0);
        assertNull(result, "Deleting an empty slot must return null");
    }

   
    @Test
    @DisplayName("EditRecipe: editing an existing recipe returns old name")
    void testEditRecipeSuccess() throws RecipeException {
        recipeBook.addRecipe(recipe1);
        String oldName = recipeBook.editRecipe(0, recipe2);
        assertEquals("Espresso", oldName,
                "editRecipe should return the name of the replaced recipe");
        assertEquals("", recipeBook.getRecipes()[0].getName(),
                "New recipe name is set to empty string after edit");
    }

    @Test
    @DisplayName("EditRecipe: editing an empty slot returns null")
    void testEditRecipeEmptySlot() throws RecipeException {
        String result = recipeBook.editRecipe(0, recipe2);
        assertNull(result, "Editing an empty slot must return null");
    }


    @Test
    @DisplayName("Recipe.setPrice: non-numeric string throws RecipeException")
    void testSetPriceInvalid() {
        assertThrows(RecipeException.class,
                () -> recipe1.setPrice("abc"),
                "Non-numeric price must throw RecipeException");
    }

    @Test
    @DisplayName("Recipe.setAmtCoffee: negative string throws RecipeException")
    void testSetAmtCoffeeNegative() {
        assertThrows(RecipeException.class,
                () -> recipe1.setAmtCoffee("-1"),
                "Negative coffee amount must throw RecipeException");
    }



    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("AddRecipe: completes within 500 ms (timeout test)")
    void testAddRecipeTimeout() {
        assertTrue(recipeBook.addRecipe(recipe1));
    }

    
    @Test
    @Disabled("INTENTIONALLY FAILING")
    @DisplayName("Disabled: wrong recipe book size assertion")
    void testIntentionallyFailing() {
        // we must replace 10 with 4
        assertEquals(10, recipeBook.getRecipes().length,
                "This will always fail");
    }
}