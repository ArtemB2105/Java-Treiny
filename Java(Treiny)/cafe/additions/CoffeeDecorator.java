package cafe.additions;

import cafe.coffee.Coffee;

public abstract class CoffeeDecorator extends Coffee {
    protected Coffee coffee;

    protected CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}
