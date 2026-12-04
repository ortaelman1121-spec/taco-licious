# 🌮 TACO-licious POS System

## Project Overview

TACO-licious is a Java-based Point of Sale (POS) application designed to help cashiers create customized taco orders, add drinks and chips with salsa, calculate prices, and generate customer receipts.

## Features

- Interactive home and order screens
- Customizable tacos with different shells and sizes
- Meat and cheese selections with extra portions
- Regular toppings, sauces, and sides
- Drink and Chips & Salsa ordering
- Automatic price calculations using BigDecimal
- Checkout and order cancellation
- Automatic receipt generation
- Basic input validation

## Technologies Used

- Java 17
- IntelliJ IDEA
- Maven
- Git
- GitHub
- Draw.io

## UML Class Diagram

![TACO-licious UML Diagram](taco-licious-uml.png)

## Interesting Code

One of the most interesting parts of my application is the reusable addPaidTopping() method.

```java
private void addPaidTopping(Taco taco, String name, String category) {
    System.out.print("Add " + name + "? (y/n): ");
    String choice = scanner.nextLine().trim();

    if (choice.equalsIgnoreCase("y")) {
        taco.addTopping(new Topping(name, category, false));

        System.out.print("Extra " + name + "? (y/n): ");
        String extraChoice = scanner.nextLine().trim();

        if (extraChoice.equalsIgnoreCase("y")) {
            taco.addTopping(new Topping(name, category, true));
        }
    }
}
```

This method reduces repetitive code by allowing me to reuse the same logic for different meats, cheeses, and regular toppings.

Another interesting feature is the Product interface, which uses polymorphism to allow tacos, drinks, and chips with salsa to be stored in the same order.

## How to Run the Application

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 17 is installed.
4. Navigate to src/main/java/com/pluralsight.
5. Open Main.java.
6. Run the application.
7. Follow the menu instructions to create an order.

## Example Order

| Product | Price |
|---|---:|
| Single Taco | $3.50 |
| Carne Asada | $1.00 |
| Extra Carne Asada | $0.50 |
| Cheddar | $0.75 |
| Medium Drink | $2.50 |
| Chips & Salsa | $1.50 |
| **Order Total** | **$9.75** |

## Receipt Generation

After confirming an order, the application generates a text receipt inside the receipts folder.

Receipt filenames follow the format:

yyyyMMdd-HHmmss.txt

## What I Learned

Throughout this capstone project, I developed a better understanding of:

- Object-oriented programming
- Encapsulation
- Interfaces
- Polymorphism
- Constructors
- Reusable methods
- ArrayLists and arrays
- Loops and switch statements
- BigDecimal calculations
- File handling
- Git version control

This project helped me understand how individual Java classes and methods work together to create a functional business application.## Application Screenshots

### Home Screen
![Home Screen](screenshots/home-screen.png)

### Order Screen
![Order Screen](screenshots/order-screen.png)

### Checkout Screen
![Checkout Screen](screenshots/checkout-screen.png)
