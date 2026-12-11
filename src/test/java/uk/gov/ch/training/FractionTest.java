package uk.gov.ch.training;

import org.junit.jupiter.api.Test;
import uk.gov.ch.training.companies.Fraction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FractionTest {

    // nominator not 0
    @Test
    void numeratorCannotBeZero() {
        assertThrows(IllegalArgumentException.class, () -> new Fraction(0, 1));
    }

    // denominator can be 0
    void denominatorCannotBeZero() {
        assertThrows(IllegalArgumentException.class, () -> new Fraction(1, 0));
    }

    // empty constructor
    @Test
    void EmptyConstructorCreatesOne() {
        Fraction f = new Fraction();

        assertEquals("1/1", f.describe());
    }

    @Test
    void singleParameterConstructorCreatesFractionWithWholeNumber() {
        Fraction f = new Fraction();

        assertEquals("5/1", f.describe());
    }

    // Double
    @Test
    void canConvertToDouble() {
        Fraction f = new Fraction(1,4);

        assertEquals(0.25, f.toDouble(), 0.001);
    }

//    @Test
//    void doubleConstructorThrowsExceptionForNan () {
//        assertThrows(IllegalArgumentException.class, () -> new Fraction(Double.NaN));
//    }

    // add
    @Test
    void canAddFractions() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 2);

        Fraction result = f1.add(f2);

        assertEquals("4/4", result.describe());
    }

    //subtract
    @Test
    void canSubtractFractions() {
        Fraction result = new Fraction(3, 4).subtract(new Fraction(1, 2));

        assertEquals("0/4", result.describe());
    }

    // multiply
    @Test
    void canMultiplyFractions() {
        Fraction result = new Fraction(3, 4).multiply(new Fraction(1, 2));

        assertEquals("3/8", result.describe());
    }

    //divide
    @Test
    void canDivideFractions() {
        Fraction result = new Fraction(3, 4).divide(new Fraction(1, 2));

        assertEquals("6/4", result.describe());
    }
    @Test
    void cannotDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> new Fraction(1, 2).divide(new Fraction(0, 1)));
    }
}
