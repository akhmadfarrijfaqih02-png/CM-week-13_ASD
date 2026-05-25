public class OrderDLL {
    Order head;
    Order tail;

    boolean isEmpty() {
        return head == null;
    }

    public void addOrder(int code, String name, int price) {
        Order newNode = new Order(code, name, price);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void sortOrder() {
        if (head == null) {
            return;
        }

        boolean swapped;

        do {
            swapped = false;
            Order current = head;

            while (current.next != null) {

                if (current.orderName.compareToIgnoreCase(current.next.orderName) > 0) {

                    int tempCode = current.orderCode;
                    String tempName = current.orderName;
                    int tempPrice = current.price;

                    current.orderCode = current.next.orderCode;
                    current.orderName = current.next.orderName;
                    current.price = current.next.price;

                    current.next.orderCode = tempCode;
                    current.next.orderName = tempName;
                    current.next.price = tempPrice;

                    swapped = true;
                }

                current = current.next;
            }

        } while (swapped);
    }

    public void printOrders() {

        if (isEmpty()) {
            System.out.println("No orders yet");
            return;
        }

        sortOrder();

        Order current = head;

        System.out.println("====================================");
        System.out.println("ORDER REPORT");
        System.out.println("====================================");
        System.out.printf("%-10s %-20s %-10s\n",
                "Code", "Order Name", "Price");

        while (current != null) {
            System.out.printf("%-10d %-20s %-10d\n",
                    current.orderCode,
                    current.orderName,
                    current.price);

            current = current.next;
        }

        System.out.println("====================================");
        System.out.println("Total Revenue : " + totalRevenue());
    }

    public int totalRevenue() {

        int total = 0;
        Order current = head;

        while (current != null) {
            total += current.price;
            current = current.next;
        }

        return total;
    }
}