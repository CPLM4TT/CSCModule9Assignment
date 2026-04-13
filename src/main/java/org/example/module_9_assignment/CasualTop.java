package org.example.module_9_assignment;

// Casual variant of a top. Different product, same interface.
// This is where the pattern starts to show its value, I can add new variants
// without touching anything that already exists.
public class CasualTop implements Top {
    @Override
    public void describe() {
        System.out.println("Casual Top: Relaxed t-shirt or casual blouse.");
    }
}
