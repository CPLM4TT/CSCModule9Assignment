package org.example.module_9_assignment;

// Concrete product, the Professional variant of a top.
// Implements the Top interface and just describes what it is.
public class ProfessionalTop implements Top {
    @Override
    public void describe() {
        System.out.println("Professional Top: Structured blouse or blazer.");
    }
}
