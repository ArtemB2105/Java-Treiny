package cafe.people;

import cafe.coffee.Coffee;
import cafe.coffee.Espresso;

public class Visitor {
    private final String name;
    private final double drinkingSpeed;
    private final Coffee preferredCoffee;
    private final String eyeColor;
    private final int shoeSize;
    private final int heightCentimeters;
    private final int swordsBehindBack;
    private final String mood;
    private Coffee coffee;
    private int secondsToDrink;

    private Visitor(Builder builder) {
        this.name = builder.name;
        this.drinkingSpeed = builder.drinkingSpeed;
        this.preferredCoffee = builder.preferredCoffee;
        this.eyeColor = builder.eyeColor;
        this.shoeSize = builder.shoeSize;
        this.heightCentimeters = builder.heightCentimeters;
        this.swordsBehindBack = builder.swordsBehindBack;
        this.mood = builder.mood;
    }

    public String getName() {
        return name;
    }

    public double getDrinkingSpeed() {
        return drinkingSpeed;
    }

    public Coffee getFavoriteCoffee() {
        return preferredCoffee;
    }

    public String getEyeColor() {
        return eyeColor;
    }

    public int getShoeSize() {
        return shoeSize;
    }

    public int getHeightCentimeters() {
        return heightCentimeters;
    }

    public int getSwordsBehindBack() {
        return swordsBehindBack;
    }

    public String getMood() {
        return mood;
    }

    public void takeCoffee(Coffee coffee) {
        this.coffee = coffee;
        secondsToDrink = (int) Math.ceil(coffee.getDrinkingTime() / drinkingSpeed);
    }

    public void drinkOneSecond() {
        if (secondsToDrink > 0) {
            secondsToDrink--;
        }
    }

    public boolean isCoffeeFinished() {
        return coffee != null && secondsToDrink <= 0;
    }

    public Coffee getCoffee() {
        return coffee;
    }

    public int getSecondsToDrink() {
        return secondsToDrink;
    }

    @Override
    public String toString() {
        return name
                + " {глаза=" + eyeColor
                + ", размер ноги=" + shoeSize
                + ", рост=" + heightCentimeters + " см"
                + ", мечей за спиной=" + swordsBehindBack
                + ", настроение=" + mood
                + ", скорость=" + drinkingSpeed
                + ", любимый кофе=" + preferredCoffee.getName()
                + "}";
    }

    public static class Builder {
        private final String name;
        private double drinkingSpeed = 1.0;
        private Coffee preferredCoffee = new Espresso();
        private String eyeColor = "неизвестно";
        private int shoeSize = 0;
        private int heightCentimeters = 0;
        private int swordsBehindBack = 0;
        private String mood = "обычное";

        public Builder(String name) {
            this.name = name;
        }

        public Builder drinkingSpeed(double drinkingSpeed) {
            this.drinkingSpeed = drinkingSpeed;
            return this;
        }

        public Builder preferredCoffee(Coffee preferredCoffee) {
            this.preferredCoffee = preferredCoffee;
            return this;
        }

        public Builder eyeColor(String eyeColor) {
            this.eyeColor = eyeColor;
            return this;
        }

        public Builder shoeSize(int shoeSize) {
            this.shoeSize = shoeSize;
            return this;
        }

        public Builder heightCentimeters(int heightCentimeters) {
            this.heightCentimeters = heightCentimeters;
            return this;
        }

        public Builder swordsBehindBack(int swordsBehindBack) {
            this.swordsBehindBack = swordsBehindBack;
            return this;
        }

        public Builder mood(String mood) {
            this.mood = mood;
            return this;
        }

        public Visitor build() {
            return new Visitor(this);
        }
    }
}
