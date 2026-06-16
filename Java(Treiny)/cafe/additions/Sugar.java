package cafe.additions;

import cafe.coffee.Coffee;

public class Sugar extends CoffeeDecorator {
    public Sugar(Coffee coffee) {
        super(coffee);
        name = coffee.getName() + " с сахаром";
        ingredients = coffee.getIngredients() + ", сахар";
        cookingTime = coffee.getCookingTime() + 1;
        drinkingTime = coffee.getDrinkingTime() + 1;
    }
}
