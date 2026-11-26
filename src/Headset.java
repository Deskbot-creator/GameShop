public class Headset {

    // Attribute
    private String name;
    private String brand;
    private boolean wireless;
    private double price;

    // Konstruktor
    public Headset(String name, String brand, boolean wireless, double price) {
        this.name = name;
        this.brand = brand;
        this.wireless = wireless;
        this.price = price;
    }

    // Getter
    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isWireless() {
        return wireless;
    }

    public double getPrice() {
        return price;
    }

    // Headset dem Shop hinzufügen
    public void addToShop(GameShop shop) {
        shop.addProduct(brand + " " + name + (wireless ? " (Wireless)" : " (Kabel)"), price);
    }
}