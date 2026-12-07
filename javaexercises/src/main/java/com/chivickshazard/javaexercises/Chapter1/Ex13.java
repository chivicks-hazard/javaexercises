package com.chivickshazard.javaexercises.Chapter1;

public class Ex13 {
    public static void main(String[] args) {
        double a, b, c, d, e, f;
        double x, y;

        // Eq. 1
        a = 3.4;
        b = 50.2;
        e = 44.5;

        // Eq. 2
        c = 2.1;
        d = 0.55;
        f = 5.9;

        x = ((e * d) - (b * f)) / ((a * d) - (b * c));
        y = ((a * f) - (e * c)) / ((a * d) - (b * c));

        System.out.println("The value of x and y are " + x + " and " + y + " respectively");
    }
}
