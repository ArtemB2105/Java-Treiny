package cafe.additions;

import cafe.coffee.Coffee;

public class Cinnamon extends CoffeeDecorator {
    public Cinnamon(Coffee coffee) {
        super(coffee);
        name = coffee.getName() + " с корицей";
        ingredients = coffee.getIngredients() + ", корица";
        cookingTime = coffee.getCookingTime() + 1;
        drinkingTime = coffee.getDrinkingTime() + 1;
    }
}
