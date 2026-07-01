package activities;

public class Product {

    private String productName;
    private String basePrice;
    private String endTime;

    public Product(String productName, String basePrice, String endTime) {
        this.productName = productName;
        this.basePrice = basePrice;
        this.endTime = endTime;
    }

    public String getProductName() {
        return productName;
    }

    public String getBasePrice() {
        return basePrice;
    }

    public String getEndTime() {
        return endTime;
    }
}