package com.food;

public class Pizza {
    private final String size;
    private final String crust;
    private final boolean extraCheese;
    private final boolean mushrooms;
    private final boolean olives;

    public Pizza(String size, String crust, boolean extraCheese, boolean mushrooms, boolean olives) {
        this.size = size;
        this.crust = crust;
        this.extraCheese = extraCheese;
        this.mushrooms = mushrooms;
        this.olives = olives;
    }

    @Override
    public String toString() {
        return "Pizza {" +
                "size='" + size + '\'' +
                ", crust='" + crust + '\'' +
                ", extraCheese=" + extraCheese +
                ", mushrooms=" + mushrooms +
                ", olives=" + olives +
                '}';
    }
}
