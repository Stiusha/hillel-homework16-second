package org.example;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        double a = 8;
        double b = 2;
        System.out.println("a=" + a + "\t" + "b=" + b + "\t" + "Sum= " + calculator.plus(a, b));
        System.out.println("a=" + a + "\t" + "b=" + b + "\t" + "Substraction= " + calculator.minus(a, b));
        System.out.println("a=" + a + "\t" + "b=" + b + "\t" + "Multiply= " + calculator.multiply(a, b));
        System.out.println("a=" + a + "\t" + "b=" + b + "\t" + "Divide= " + calculator.divine(a, b));
    }
}