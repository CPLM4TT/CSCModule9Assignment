package org.example.module_9_assignment;

// Same structure as ProfessionalGarmentFactory, just wired to the Casual products.
public class CasualGarmentFactory implements GarmentFactory {
    @Override
    public Top createTop() { return new CasualTop(); }

    @Override
    public Pants createPants() { return new CasualPants(); }

    @Override
    public Shoes createShoes() { return new CasualShoes(); }
}