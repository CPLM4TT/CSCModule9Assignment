package org.example.module_9_assignment;

// This is the abstract factory interface, the core of the whole pattern.
// Any factory we create has to implement these three methods.
// The point is that the client never needs to know which specific factory it's using.
public interface GarmentFactory {
    Top createTop();
    Pants createPants();
    Shoes createShoes();
}
