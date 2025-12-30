package PizzaSystem;

public abstract class Pizza extends BaseFunctionalities implements PizzaInterface{


public void orderPizza(int size) {

       int price = size * 100;
    System.out.println("Pizza Ordered");
    System.out.println("Price: ");
    System.out.println(price);
    
}
    public void orderPizza(int size, int extracheeseCharge) {
        int price = ((size * 200) + extracheeseCharge);
        System.out.println("Pizza Ordered");
        System.out.println("Price: ");
        System.out.println(price);
    }


public void cancelPizza() {
    System.out.println("Pizza Cancelled");
}
}
