package com.food;

public class Main {
    public static void main(String[] args) {
        Pizza order1 = new PizzaBuilder()
                .setSize("Large")
                .setCrust("Thin")
                .addExtraCheese()
                .addMushrooms()
                .build();

        Pizza order2 = new PizzaBuilder()
                .setSize("Small")
                .setCrust("Cheese Burst")
                .addOlives()
                .build();

        System.out.println("Order 1: " + order1);
        System.out.println("Order 2: " + order2);
    }
}
