import java.util.Scanner;

public class Sell {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ShoppingCart cart = new ShoppingCart();

        int choice;

        do {

            System.out.println("\n==============================");
            System.out.println(" E-COMMERCE SHOPPING CART");
            System.out.println("==============================");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    cart.displayProducts();
                    break;

                case 2:
                    System.out.print(
                            "Enter Product ID: ");
                    cart.addToCart(scanner.nextInt());
                    break;

                case 3:
                    System.out.print(
                            "Enter Product ID: ");
                    cart.removeFromCart(scanner.nextInt());
                    break;

                case 4:
                    cart.viewCart();
                    break;

                case 5:
                    cart.checkout();
                    break;

                case 6:
                    System.out.println(
                            "Thank you for shopping!"
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice!"
                    );
            }

        } while (choice != 6);

        scanner.close();
    }
}