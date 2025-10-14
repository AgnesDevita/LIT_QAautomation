public class Electronics extends Product{
    private String brand;
    private String model;

    public Electronics(String name, double price, String brand, String model) {
        super(name, price);
        this.brand = brand;
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String getProductDetails() {
        return super.getProductDetails() + ", Brand: " + brand + ", Model: " + model;
    }
}
