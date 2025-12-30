package PizzaSystem;

//* orderId, price, pizzaType, size
//* getters/setters

public class Customer implements CustomerInterface {



private String pizzaType;
private int size;



//user defined
Customer(String pizzaType,int size){
    this.pizzaType=pizzaType;
    this.size=size;
}

//default constructor
Customer(){
    this.pizzaType=null;
    this.size=0;

}



    public String getPizzaType() {
        return pizzaType;
    }

    public void setPizzaType(String pizzaType) {
        this.pizzaType = pizzaType;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
