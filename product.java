// Part B : 2 Implementation and Optimization

class Product {
    int productId;
    String productName;
    String category;
    double price;
    int stockQuantity;

    public Product(int productId, String productName, String category, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return productId + " | " + productName + " | " + category + " | $" + price + " | Stock: " + stockQuantity;
    }
}