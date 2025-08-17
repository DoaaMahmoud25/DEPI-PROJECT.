package Inheritance;

public class StoreApp {
        public static void main(String[] args) {
            Product p1 = new Product("D005", "Wireless Mouse", 250.0, true);

            System.out.println("Product Details:");
            System.out.println("ID: " + p1.getProductId());
            System.out.println("Name: " + p1.getProductName());
            System.out.println("Price: " + p1.getPrice());
            System.out.println("Stock: " + (p1.isInStock() ? "Available" : "Out of stock"));



            System.out.println("--- Updating Price ---");
            p1.setPrice(300.0);     // valid update
            p1.setPrice(-50.0);     // invalid update

            System.out.println("--- Updating Stock ---");
            p1.setInStock(false);
        }
    }

