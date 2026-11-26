public class VideoGame {

    private String name;
    private double price;
    private String genre;


    public VideoGame(String name, double price, String genre) {
        this.name = name;
        this.price = price;
        this.genre = genre;

    }

    public void registerProduct(GameShop shop) {
        shop.addProduct( name, price);
        System.out.println("Name = " + name);
        System.out.println("Preis = " + price);
        System.out.println("Genre: " + genre );
    }




}
