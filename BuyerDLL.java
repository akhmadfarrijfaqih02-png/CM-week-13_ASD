public class BuyerDLL {
    Buyer head;
    Buyer tail;

    boolean isEmpty() {
        return head == null;
    }

    public void addQueue(int queue, String name, String phone) {
        Buyer newNode = new Buyer(queue, name, phone);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Buyer current = head;

        System.out.println("====================================");
        System.out.println("Current Queue");
        System.out.println("====================================");
        System.out.printf("%-5s %-15s %-15s\n",
                "No", "Name", "Phone");

        while (current != null) {
            System.out.printf("%-5d %-15s %-15s\n",
                    current.queueNumber,
                    current.name,
                    current.phoneNumber);

            current = current.next;
        }

        System.out.println("====================================");
    }

    public Buyer removeFront() {
        if (isEmpty()) {
            return null;
        }

        Buyer removed = head;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }

        return removed;
    }
}