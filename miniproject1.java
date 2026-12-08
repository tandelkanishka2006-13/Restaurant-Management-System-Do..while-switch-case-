
package Dec3;

import java.util.Scanner;

public class miniproject1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, item, quantity;
        double total = 0;

        String[] food = {"Pizza", "Burger", "Pasta",
                         "Sandwich", "Coffee"};

        int[] price = {200, 100, 150, 80, 50};

        do {

            System.out.println("\n===== RESTAURANT MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Food Menu");
            System.out.println("2. Place Food Order");
            System.out.println("3. Calculate Total Bill");
            System.out.println("4. Apply Discount");
            System.out.println("5. Cancel Order");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n----- FOOD MENU -----");

                    for (int i = 0; i < food.length; i++) {
                        System.out.println((i + 1) + ". "
                                + food[i] + " - Rs. " + price[i]);
                    }

                    break;

                case 2:

                    System.out.print("Enter Item Number: ");
                    item = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    quantity = sc.nextInt();

                    if (item >= 1 && item <= 5 && quantity > 0) {

                        total += price[item - 1] * quantity;

                        System.out.println("You ordered "
                                + food[item - 1]);

                        System.out.println("Order placed successfully!");

                    } else {

                        System.out.println("Invalid Order!");

                    }

                    break;

                case 3:

                    System.out.println("Total Bill = Rs. " + total);

                    break;

                case 4:

                    double discount = total * 0.10;
                    double finalBill = total - discount;

                    System.out.println("Discount = Rs. " + discount);
                    System.out.println("Final Bill = Rs. " + finalBill);

                    break;

                case 5:

                    total = 0;

                    System.out.println("Order Cancelled!");

                    break;

                case 6:

                    System.out.println("Thank You! Visit Again.");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

        sc.close();

    }

}
