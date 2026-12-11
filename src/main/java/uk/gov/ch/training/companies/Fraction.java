package uk.gov.ch.training.companies;

public class Fraction {
    private final int numerator;
    private final int denominator;

    public Fraction() {
        this(1,1);
    }

    public Fraction(int num) {
        this(num, 1);
    }


    public Fraction(int num, int den) {
        if (num == 0) {
            throw new IllegalArgumentException("Numerator cannot be zero");
        }
        numerator = num;
        denominator = den;
    }

    public String describe(){
        return numerator + "/" + denominator;
    }

    public double toDouble(){
        return (double) numerator / denominator;
    }

    // add fraction
    public Fraction add(Fraction other) {

        int num = numerator * other.denominator + other.numerator * denominator;
        int den = denominator * other.denominator;

        return new Fraction(num, den);
    }

    // subtract fraction
    public Fraction subtract(Fraction other) {

        int num = numerator * other.denominator - other.numerator * denominator;
        int den = denominator * other.denominator;

        return new Fraction(num, den);
    }

    //multiply
    public Fraction multiply(Fraction other) {

        int num = numerator * other.numerator;
        int den = denominator * other.denominator;

        return new Fraction(num, den);
    }

    //divide
    public Fraction divide(Fraction other) {
        int num = numerator * other.denominator;
        int den = denominator * other.numerator;

        return new Fraction(num, den);
    }

    // gdc - federico answer
    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }


}
