package cafe.coffee;

public abstract class Coffee {
    protected String name;
    protected String ingredients;
    protected int cookingTime;
    protected int drinkingTime;

    public String getName() {
        return name;
    }

    public String getIngredients() {
        return ingredients;
    }

    public int getCookingTime() {
        return cookingTime;
    }

    public int getDrinkingTime() {
        return drinkingTime;
    }

    @Override
    public String toString() {
        return name + " (" + ingredients + ")";
    }
}
