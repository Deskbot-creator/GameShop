

public class Main {

    public static void main(String[] args) {

        GameShop shop = new GameShop("PixelPlanet");

        System.out.println("=== Willkommen bei PixelPlanet ===");
        System.out.println("Der Shop wird geöffnet...\n");

        //Schüler 1 - Videospiel
        VideoGame videoGame = new VideoGame("GTA IV", 89.99, "Action");
        videoGame.registerProduct(shop);

        //Schüler 2 - Spielkonsole


        //Schüler 3 - Controller
        Controller controller = new Controller("Xbox Wireless Controller", 59.99, "Schwarz", true);
        controller.registerProduct(shop);

        //Schüler 4 - Gaming-Headset :
        Headset headset = new Headset("Air", "Apple", true, 549.00);
        headset.addToShop(shop);

        shop.showStatus();


    }


}