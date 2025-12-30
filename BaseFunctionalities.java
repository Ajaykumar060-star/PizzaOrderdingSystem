package PizzaSystem;

public  abstract class BaseFunctionalities implements BaseFunctionalitiesInterface {
    private int orderId;
    private int price;

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getPrice() {
        return price;
    }
}
