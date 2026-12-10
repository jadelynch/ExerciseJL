package uk.gov.ch.training;

import java.util.Scanner;

import static java.lang.Math.floor;

public class EasterComputus {

    public static int[] computeEasterDay(int year) {

        int a = year % 19;
        int b = (int)Math.floor (year % 100);
        int c = year % 100;
        int d = (int)floor (b / 4);
        int e = b % 4;
        int f = (int)floor((b + 8.0) / 25.0);
        int g = (int)floor ((b - f + 1) / 3);
        int h = ((19 * a + b - d - g + 15) % 30);
        int s = (int)floor (c / 4);
        int k = c % 4;
        int q = (32 + 2 * e + 2 * s - h - k) % 7;
        int m = (int)floor ((a + 11 * h + 22 * q) / 451);
        int month = (int)floor ((h + q - 7 * m + 114) / 31);
        int day = ((h + q - 7 * m + 114) % 31) + 1;


        return new int[]{year, month, day};
    }

    static Scanner scanner = new Scanner(System.in);
    static void main(String[] args) {
        System.out.println("Enter a year to compute the date of Easter Sunday:");
        int year = scanner.nextInt();
        int[] easterDate = computeEasterDay(year);
        System.out.printf("Easter Sunday in %d is on %d/%d/%d%n", easterDate[0], easterDate[1], easterDate[2], easterDate[0]);
    }

}
