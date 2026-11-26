public class Main {

    public static void main(String[] args) {

        GameShop shop = new GameShop("PixelPlanet");

        System.out.println("=== Willkommen bei PixelPlanet ===");
        System.out.println("Der Shop wird geöffnet...\n");

        //Schüler 1 - Videospiel

        //Schüler 2 - Spielkonsole
        Console console = new Console("PlayStation 5", 499.00,1000);
        console.registerProduct(shop);

        //Schüler 3 - Controller

        //Schüler 4 - Gaming-Headset

        shop.showStatus();

    }


}