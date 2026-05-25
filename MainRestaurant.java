import java.util.Scanner;

public class MainRestaurant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BuyerDLL queueList = new BuyerDLL();
        OrderDLL orderList = new OrderDLL();

        int choice;
        int queueNumber = 1;

        do {

            System.out.println("\n================================");
            System.out.println("ROYAL DELISH RESTAURANT");
            System.out.println("================================");
            System.out.println("1. Add Queue");
            System.out.println("2. Print Queue");
            System.out.println("3. Process Order");
            System.out.println("4. Order Report");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Choose menu : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Buyer Name : ");
                    String name = sc.nextLine();

                    System.out.print("Phone Number : ");
                    String phone = sc.nextLine();

                    queueList.addQueue(queueNumber, name, phone);

                    System.out.println("Queue added successfully");
                    System.out.println("Queue Number : " + queueNumber);

                    queueNumber++;

                    break;

                case 2:

                    queueList.printQueue();

                    break;

                case 3:

                    Buyer served = queueList.removeFront();

                    if (served == null) {

                        System.out.println("Queue is empty");

                    } else {

                        System.out.println("Buyer Served : " + served.name);

                        System.out.print("Order Code : ");
                        int code = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Order Name : ");
                        String orderName = sc.nextLine();

                        System.out.print("Price : ");
                        int price = sc.nextInt();

                        orderList.addOrder(code, orderName, price);

                        System.out.println("Order saved successfully");
                    }

                    break;

                case 4:

                    orderList.printOrders();

                    break;

                case 5:

                    System.out.println("Program finished");

                    break;

                default:

                    System.out.println("Menu not available");
            }

        } while (choice != 5);
    }
}