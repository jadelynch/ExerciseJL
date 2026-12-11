package uk.gov.ch.training.companies;


public class Greeter {

    private String greeting;

    public Greeter() {
        this("Hello");
    }

    public Greeter(String greeting) {
        // Overloaded constructor
        this.greeting = greeting;
    }

    public String greet() {
        return greet("World");
    }

    public String greet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name should not be null or blank");
        }
        return greeting + ", " + name + "!";
    }

}
