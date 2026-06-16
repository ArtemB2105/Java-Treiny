package cafe.additions;

import cafe.coffee.Coffee;

public class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
        name = coffee.getName() + " с молоком";
        ingredients = coffee.getIngredients() + ", молоко";
        cookingTime = coffee.getCookingTime() + 1;
        drinkingTime = coffee.getDrinkingTime() + 2;
    }
}
