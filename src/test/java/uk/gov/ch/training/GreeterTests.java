package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import uk.gov.ch.training.companies.Greeter;

import static org.junit.jupiter.api.Assertions.*;

public class GreeterTests {
    private Greeter greeter = new Greeter();

    @Test
    public void greeterGreetsPersonByName() {
        assertEquals("Hello, Ada!", greeter.greet("Ada"));
    }

    @Test
    public void greeterThrowsExceptionForNull() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(null));
    }

    @Test
    public void greeterThrowsExceptionForBlank() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet("   "));
    }

    @Test
    public void greeterThrowsExceptionForEmpty() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(""));
    }

    @Test
    public void greeterDefaultSaysHello() {
        assertTrue(greeter.greet("Ada").startsWith("Hello"));
    }

    @Test
    public void greeterUsesGreetingGiven() {
        Greeter yoGreeter = new Greeter("Yo");
        assertEquals("Yo, Ada!", yoGreeter.greet("Ada"));
    }

    @Test
    public void greeterGreetsWorldWithOverload() {
        assertEquals("Hello, World!", greeter.greet());
    }

}

