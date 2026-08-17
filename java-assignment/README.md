# Java OOP Assignment

Two Java programs demonstrating abstract classes, interfaces, packages, static members and method overriding.

## Q1 — Online Food Delivery System
Packages: `food.model`, `food.service`, `food.utility`, `food.main`

- Abstract class `FoodOrder` with `calculateDeliveryCharge()`
- Interface `Discountable` with `applyDiscount()`
- `RegularOrder` — Rs. 80 delivery, 10% discount
- `PremiumOrder` — Rs. 50 delivery, 15% discount
- `OrderUtility` — validation and order summary

Run:
```
cd Q1
javac food/main/Main.java
java food.main.Main
```

## Q2 — Smart Library Resource Management System
Packages: `library.model`, `library.service`, `library.util`, `library.main`

- Abstract class `LibraryResource` with `calculateFine(int overdueDays)`
- Interface `Printable` with `printDetails()`
- `Book` — Rs. 5/day fine
- `DigitalResource` — Rs. 2/day fine
- `InputValidator` — resource ID (>0) and fine days (>=0)

Run:
```
cd Q2
javac library/main/Main.java
java library.main.Main
```
