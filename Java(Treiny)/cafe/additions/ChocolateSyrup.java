package cafe.additions;

import cafe.coffee.Coffee;

public class ChocolateSyrup extends CoffeeDecorator {
    public ChocolateSyrup(Coffee coffee) {
        super(coffee);
        name = coffee.getName() + " с шоколадным сиропом";
        ingredients = coffee.getIngredients() + ", шоколадный сироп";
        cookingTime = coffee.getCookingTime() + 2;
        drinkingTime = coffee.getDrinkingTime() + 2;
    }
}
