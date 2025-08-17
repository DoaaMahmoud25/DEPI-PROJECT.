package Inheritance;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private boolean inStock;

    // constructor
    public Product(String productId, String productName, double price, boolean inStock) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.inStock = inStock;
    }

    // check price before prechaise
    public void setPrice(double newPrice) {
        if (price < 0) {
            System.out.println("Price cannot be negative. Setting price to 0.0 by default");
            this.price = 0.0;
        } else {
            this.price = price;
            this.inStock = inStock;

        }


        // setter methods (update price)

            System.out.println("current price:" + price);
            if (newPrice < 0) {
                System.out.println("New price cannot be negative. Update skipped");
            } else {
                this.price = newPrice;
                System.out.println("Updated price: " + price);
            }
        }

    // setter methods (update Instock)

    public void setInStock(boolean status) {
        System.out.println("Current stock status: " + (inStock ? "In stock" : "Out of stock"));

        this.inStock = status;

        System.out.println("New stock status: " + (inStock ? "In stock" : "Out of stock"));
    }

    //  Getter Methods
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public boolean isInStock() {
        return inStock;
    }

}
