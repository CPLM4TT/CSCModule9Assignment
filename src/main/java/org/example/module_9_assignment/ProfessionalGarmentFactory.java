package org.example.module_9_assignment;

// Concrete factory for the Professional variant.
// This is what actually builds the objects, it knows which classes to instantiate,
// but the client code never has to.
public class ProfessionalGarmentFactory implements GarmentFactory {
    @Override
    public Top createTop() { return new ProfessionalTop(); }

    @Override
    public Pants createPants() { return new ProfessionalPants(); }

    @Override
    public Shoes createShoes() { return new ProfessionalShoes(); }
}
