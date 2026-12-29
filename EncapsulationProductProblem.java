/*
 * Problem: Product Inventory using Encapsulation
 *
 * Create a class Product with private fields:
 *   - productId (int)
 *   - productName (String)
 *   - price (double)
 *   - stock (int)
 *
 * Provide public getter methods for all fields and setter
 * methods with validation:
 *   - setPrice(price) - accept only a positive price
 *   - setStock(stock) - accept only stock >= 0
 *
 * Add methods:
 *   - addStock(quantity)  - increases stock if quantity > 0
 *   - sell(quantity)      - reduces stock only if enough
 *                           stock is available, and prints
 *                           the total bill amount
 *
 * In main(), create a product, add stock, sell some items,
 * try selling more than the available stock, and print
 * the final product details.
 */

class Product {
    private int productId;
    private String productName;
    private double price;
    private int stock;

    Product(int productId, String productName, double price, int stock) {
        this.productId = productId;
        this.productName = productName;
        setPrice(price);
        setStock(stock);
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price");
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Invalid stock");
        }
    }

    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
            System.out.println("Added " + quantity + " items. Stock now: " + stock);
        } else {
            System.out.println("Invalid quantity");
        }
    }

    public void sell(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            System.out.println("Sold " + quantity + " items. Bill: Rs. " + (quantity * price));
        } else {
            System.out.println("Cannot sell " + quantity + " items. Available stock: " + stock);
        }
    }
}

public class EncapsulationProductProblem {
    public static void main(String[] args) {
        Product p = new Product(101, "Wireless Mouse", 799, 20);

        p.addStock(10);
        p.sell(5);
        p.sell(100);   // more than stock, rejected

        System.out.println("Product ID: " + p.getProductId());
        System.out.println("Product Name: " + p.getProductName());
        System.out.println("Price: Rs. " + p.getPrice());
        System.out.println("Stock left: " + p.getStock());
    }
}
