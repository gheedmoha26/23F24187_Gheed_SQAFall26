package onlineshoppingsystem;

import java.util.Scanner;

public class OnlineShoppingSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;
        int n;

        while (true) {
            System.out.print("Enter number of products: ");

            if (input.hasNextInt()) {
                n = input.nextInt();

                if (n > 0) {
                    break;
                }
            } else {
                input.next();
            }

            System.out.println("Invalid number. Try again.");
        }

        for (int i = 1; i <= n; i++) {

            double price;
            int quantity;

            while (true) {
                System.out.print("Enter product price: ");

                if (input.hasNextDouble()) {
                    price = input.nextDouble();

                    if (price >= 0 && Double.isFinite(price)) {
                        break;
                    }
                } else {
                    input.next();
                }

                System.out.println("Invalid price. Try again.");
            }

            while (true) {
                System.out.print("Enter quantity: ");

                if (input.hasNextInt()) {
                    quantity = input.nextInt();

                    if (quantity > 0) {
                        break;
                    }
                } else {
                    input.next();
                }

                System.out.println("Invalid quantity. Try again.");
            }

            total = total + (price * quantity);
        }

        System.out.println("Total price: " + total + " OMR");

        double discount = 0;

        if (total >= 100) {
            discount = total * 0.10;
        } else {
            discount = 0;
        }

        double finalPrice = total - discount;

        System.out.println("Discount: " + discount + " OMR");
        System.out.println("Final price: " + finalPrice + " OMR");
    }
}
