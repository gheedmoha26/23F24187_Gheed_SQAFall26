package onlineshoppingsystem;

import java.util.Scanner;

public class OnlineShoppingSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;

        System.out.print("Enter number of products: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter product price: ");
            double price = input.nextDouble();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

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
