package PizzaSystem;
//* orderId, price
//* orderPizza(int size), cancelPizza()
//        * Unique: addExtraToppings() → prints "Extra Toppings Added"

//orderPizza(int size):
//        * Sets price = size * 100 (Regular) or size * 200 (Premium)
//        * Prints "Pizza Ordered"
//        * Prints "Price: " + price
//
//cancelPizza():
//        * Prints "Pizza Cancelled"
public class RegularPizza extends Pizza implements RegularPizzaInterface{
    @Override
    public void cancelPizza() {
        System.out.println("Regular Pizza Cancelled - No Refund");
    }


    public void addExtraToppings() {
    System.out.println("Extra Toppings Added");
}
}
