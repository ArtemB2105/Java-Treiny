package cafe.service;

import cafe.coffee.Coffee;
import cafe.people.Visitor;

public class Kitchen {
    public Coffee giveCoffee(Visitor visitor) {
        Coffee coffee = visitor.getFavoriteCoffee();
        System.out.println("Кухня готовит " + coffee.getName() + " для посетителя " + visitor.getName());
        System.out.println("Время приготовления: " + coffee.getCookingTime() + " сек.");
        return coffee;
    }
}
