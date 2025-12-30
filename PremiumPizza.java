package PizzaSystem;
//* orderId, price
//* orderPizza(int size), cancelPizza()
//        * Unique: addGourmetCrust() → prints "Gourmet Crust Added"

//orderPizza(int size):
//        * Sets price = size * 100 (Regular) or size * 200 (Premium)
//        * Prints "Pizza Ordered"
//        * Prints "Price: " + price
//
//cancelPizza():
//        * Prints "Pizza Cancelled"
public class PremiumPizza extends Pizza implements PizzaInterface {


 public void addGourmetCrust() {
        System.out.println("Gourmet Crust Added");
 }
}
