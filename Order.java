public class Order {
    int orderCode;
    String orderName;
    int price;

    Order prev;
    Order next;

    public Order(int orderCode, String orderName, int price) {
        this.orderCode = orderCode;
        this.orderName = orderName;
        this.price = price;
    }
}