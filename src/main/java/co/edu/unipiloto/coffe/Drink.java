package co.edu.unipiloto.coffe;

public class Drink {
    private String name;
    private String description;
    private int imageResourceId;

    // Array de bebidas
    public static final Drink[] drinks = {
            new Drink("Latte", "Espresso con leche vaporizada", R.drawable.latte),
            new Drink("Cappuccino", "Espresso con leche y espuma", R.drawable.cappuccino),
            new Drink("Espresso", "Café negro intenso", R.drawable.espresso),
            new Drink("Logo Starbucks", "Logo oficial de Starbucks", R.drawable.logo)
    };

    // Constructor privado
    private Drink(String name, String description, int imageResourceId) {
        this.name = name;
        this.description = description;
        this.imageResourceId = imageResourceId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getImageResourceId() { return imageResourceId; }

    // ArrayAdapter mostrará este texto
    @Override
    public String toString() {
        return name;
    }
}
