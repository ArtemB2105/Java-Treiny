package demo;

import cafe.Cafe;
import cafe.additions.ChocolateSyrup;
import cafe.additions.Cinnamon;
import cafe.additions.Milk;
import cafe.additions.Sugar;
import cafe.coffee.Americano;
import cafe.coffee.Cappuccino;
import cafe.coffee.Latte;
import cafe.people.Visitor;

public class Demo {
    public static void main(String[] args) {
        Cafe cafe = new Cafe("Грустно и вкусно");

        Visitor anna = new Visitor.Builder("Анна").eyeColor("зеленые").shoeSize(38).heightCentimeters(168).swordsBehindBack(2).mood("шаловливое").drinkingSpeed(1.2).preferredCoffee(new Sugar(new Milk(new Americano()))).build();

        Visitor boris = new Visitor.Builder("Борис").eyeColor("карие").shoeSize(43).heightCentimeters(181).swordsBehindBack(1).mood("приветливое").drinkingSpeed(0.8).preferredCoffee(new ChocolateSyrup(new Cappuccino())).build();

        Visitor clara = new Visitor.Builder("Клара").eyeColor("голубые").shoeSize(36).heightCentimeters(162).swordsBehindBack(3).mood("веселое").drinkingSpeed(1.6).preferredCoffee(new Cinnamon(new Sugar(new Latte()))).build();

        cafe.enter(anna);
        cafe.enter(boris);
        cafe.enter(clara);

        cafe.workUntilClosed();
    }
}


// javac cafe\coffee\*.java cafe\additions\*.java cafe\people\*.java cafe\queue\*.java cafe\service\*.java cafe\Cafe.java demo\Demo.java
// java demo.Demo