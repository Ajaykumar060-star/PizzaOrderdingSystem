package PizzaSystem;

//* Create 2 Customers (1 REGULAR, 1 PREMIUM)
//* Use if-condition to route
//* Call unique method for each

/*
1. This project is about Pizza Ordering System.

  2. We created 4 files:
     (Customer, RegularPizza, PremiumPizza Main)

  3. In Customer.java we created 4 variables-(orderid,price,pizzatype,sizw)
    After creating variables, we created getter and setter methods.

  4. In RegularPizza.java we created 2 variables(orderid  and  price)
     This class contains methodsorderPizza()cancelPizza()
    Also it has addEx traTopping s
  5. In PremiumPizza.java we created 2 variables:(orderid  and  price)
     This class contains methodsorderPizza()cancelPizza()
    Also it has addGourmetCrust
  6. To remove redundancy, we created abstract classes
     like BaseFunctionalities and Pizza.
  7. Interfaces are created to attain security.
  8. Method overriding is done in PremiumPizza.
  9. Method overloading is done in Pizza
  10. applied user defined constructor and default constructor

 */

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("REGULAR",3);// userdefined

        PremiumPizza p1 = new PremiumPizza();
        RegularPizza r1 = new RegularPizza();

        System.out.println("CUSTOMER-1:REGULAR");

        if (c1.getPizzaType()==("REGULAR")) {
            r1.orderPizza(c1.getSize());
            r1.addExtraToppings();
            r1.cancelPizza();//override
        }
        Customer c2 = new Customer();//DEFAULT CONSTRUCTOR
        System.out.println("CUSTOMER-2:PREMIUM");
        c2.setPizzaType("PREMIUM");
        c2.setSize(2);



        if (c2.getPizzaType()==("PREMIUM")) {
            p1.orderPizza(c2.getSize(),3000);//overloading
            p1.addGourmetCrust();
        }


    }
}
