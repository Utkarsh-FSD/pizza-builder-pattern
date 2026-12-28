package com.food;

public class PizzaBuilder {
    private String size = "Medium";
    private String crust = "Classic";
    private boolean extraCheese;
    private boolean mushrooms;
    private boolean olives;

    public PizzaBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    public PizzaBuilder setCrust(String crust) {
        this.crust = crust;
        return this;
    }

    public PizzaBuilder addExtraCheese() {
        this.extraCheese = true;
        return this;
    }

    public PizzaBuilder addMushrooms() {
        this.mushrooms = true;
        return this;
    }

    public PizzaBuilder addOlives() {
        this.olives = true;
        return this;
    }

    public Pizza build() {
        return new Pizza(size, crust, extraCheese, mushrooms, olives);
    }
}
