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
    }
}
