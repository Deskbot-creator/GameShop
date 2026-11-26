public class Console {
    private String name;
    private double price;
    private int storage;

    public Console(String name, double price, int storage) {
        this.name = name;
        this.price = price;
        this.storage = storage;
    }

    public void registerProduct(GameShop shop) {
        shop.addProduct( name, price);
        System.out.println("Name = " + name);
        System.out.println("Price = " + price);
        System.out.println("Speicher: " + storage + " GB");
    }
}
