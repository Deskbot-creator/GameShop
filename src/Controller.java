public class Controller {
    private String name;
    private double price;
    private String color;
    private boolean wireless;

    public Controller(String name, double price, String color, boolean wireless) {
        this.name = name;
        this.price = price;
        this.color = color;
        this.wireless = wireless;
    }

    public void registerProduct(GameShop shop) {
        shop.addProduct(name, price);
    }
}