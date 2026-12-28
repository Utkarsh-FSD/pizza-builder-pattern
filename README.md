# pizza-builder-pattern
Java Maven project demonstrating the Builder Design Pattern by constructing custom Pizza objects step by step using method chaining without modifying the original Pizza class.

# Builder Design Pattern — Custom Pizza Order

A Java Maven project demonstrating the **Builder Design Pattern**. It constructs `Pizza` objects step by step using method chaining without modifying the original `Pizza` class.

## Problem Statement
An existing food ordering application contains a `Pizza` class with the following properties: 
- Size
- Crust
- Extra cheese
- Mushrooms
- Olives

Because other modules depend on it, `Pizza` must remain unchanged. This project introduces a separate supporting class (`PizzaBuilder`) so developers can configure pizza options in a readable sequence and generate multiple distinct `Pizza` objects cleanly.

## How to Run

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/pizza-builder-pattern.git](https://github.com/Utkarsh-FSD/pizza-builder-pattern.git)

   
## Project Structure
```text
pizza-builder-pattern/
├── pom.xml
├── .gitignore
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── food/
                    ├── Pizza.java
                    ├── PizzaBuilder.java
                    └── Main.java
