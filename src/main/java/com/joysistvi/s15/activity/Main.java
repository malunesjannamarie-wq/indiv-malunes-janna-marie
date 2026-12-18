
package com.joysistvi.s15.activity;

public class Main {

    public static void testPen(Pen pen) {

        System.out.println(pen);
        pen.write();
        pen.refill();
        pen.prepareToWrite();

    }

    public static void main(String[] args) {

        // Create objects using Pen reference
        Pen pen = new Pen("Generic", "Blue", 18.0);

        Pen ballpen = new Ballpen(
                "Pilot", "Black", 20.0, 1.0);

        Pen marker = new Marker(
                "Pentel", "Red", 35.0, true);

        Pen pencil = new Pencil(
                "Mongol", "Yellow", 10.0, "2B");


        // Test Pen
        System.out.println("=== Pen ===");
        testPen(pen);

        // Test Ballpen
        System.out.println("\n=== Ballpen ===");
        testPen(ballpen);

        // Test Marker
        System.out.println("\n=== Marker ===");
        testPen(marker);

        // Test Pencil
        System.out.println("\n=== Pencil ===");
        testPen(pencil);


        // Method Overloading
        System.out.println("\n=== Overloading ===");

        Pen writingDemo = new Ballpen(
                "Pilot", "Black", 20.0, 1.0);

        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");

    }
}
