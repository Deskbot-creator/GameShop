public class GameShop {


    //Atribute
    private String name;
    private int productCount;
    private double totalValue;

    public GameShop(String name) {
        this.name = name;
        this.productCount = 0;
        this.totalValue = 0;
    }

    //Produkt hinzufügen
    public void addProduct(String productName, double price) {

        productCount++;
        this.totalValue += price;

        System.out.printf("Produkt hinzugefügt: %s - %.2f Euro%n", productName, price);

    }

    public void showStatus() {
        System.out.println("\n=== Shop-Übersicht ===");
        System.out.println("Shop: " + name);
        System.out.println("Product count: " + productCount);
        System.out.printf("Warenwert: %.2f Euro%n ",totalValue);
    }




}
