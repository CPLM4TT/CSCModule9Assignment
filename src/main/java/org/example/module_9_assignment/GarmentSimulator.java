package org.example.module_9_assignment;

public class GarmentSimulator {

    // This method only knows about the GarmentFactory interface.
    // It has no idea whether it's getting Professional, Casual, or Party products.
    // That's exactly the point: the client is decoupled from the concrete classes.
    public static void assembleOutfit(GarmentFactory factory) {
        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        System.out.println("--- Outfit ---");
        top.describe();
        pants.describe();
        shoes.describe();
        System.out.println();
    }

    public static void main(String[] args) {
        // Testing all three variants.
        // To swap variants I just pass a different factory, assembleOutfit doesn't change at all.
        System.out.println("=== Professional Outfit ===");
        assembleOutfit(new ProfessionalGarmentFactory());

        System.out.println("=== Casual Outfit ===");
        assembleOutfit(new CasualGarmentFactory());

        System.out.println("=== Party Outfit ===");
        assembleOutfit(new PartyGarmentFactory());
    }
}
