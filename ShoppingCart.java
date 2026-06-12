import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> products;
    private ArrayList<Product> cart;

    public ShoppingCart() {

        products = new ArrayList<>();
        cart = new ArrayList<>();

        products.add(new Product(1, "Laptop", 55000));
        products.add(new Product(2, "Smartphone", 25000));
        products.add(new Product(3, "Headphones", 2000));
        products.add(new Product(4, "Smart Watch", 3500));
        products.add(new Product(5, "Keyboard", 1200));
    }

    public void displayProducts() {

        System.out.println("\n===== Available Products =====");

        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void addToCart(int id) {

        for (Product product : products) {

            if (product.getId() == id) {
                cart.add(product);

                System.out.println(
                        product.getName()
                        + " added to cart."
                );
                return;
            }
        }

        System.out.println("Product not found.");
    }

    public void removeFromCart(int id) {

        for (Product product : cart) {

            if (product.getId() == id) {

                cart.remove(product);

                System.out.println(
                        product.getName()
                        + " removed from cart."
                );
                return;
            }
        }

        System.out.println("Product not found in cart.");
    }

    public void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("\nCart is empty.");
            return;
        }

        double total = 0;

        System.out.println("\n===== Shopping Cart =====");

        for (Product product : cart) {

            System.out.println(product);
            total += product.getPrice();
        }

        System.out.println("----------------------");
        System.out.println("Total: ₹" + total);
    }

    public void checkout() {

        if (cart.isEmpty()) {

            System.out.println(
                    "\nCart is empty. Nothing to checkout."
            );
            return;
        }

        double total = 0;

        for (Product product : cart) {
            total += product.getPrice();
        }

        System.out.println("\n===== CHECKOUT =====");
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Order placed successfully!");

        cart.clear();
    }
}