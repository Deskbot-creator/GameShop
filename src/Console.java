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
<<<<<<< HEAD
        shop.addProduct(name, price);
    }
}
=======
        shop.addProduct( name, price);
        System.out.println("Name = " + name);
        System.out.println("Price = " + price);
        System.out.println("Speicher: " + storage + " GB");
    }
}
>>>>>>> 6e4411197c675f2dba01a173491f3af5482ea0f0
