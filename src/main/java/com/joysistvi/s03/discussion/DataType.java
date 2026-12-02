package com.joysistvi.s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isAcative = false;
        char middleInitial = 'V';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000;
        long num4 = 10_000_0000000L;
        float price = 10.56987F;
        double price2 = 69.3456789876;
        String firstName = "Janna Marie";
        String lastName = "Malunes";

        System.out.println(isAcative);

        // Expected Output: Malunes, Janna V.
        System.out.println("Full Name: " + lastName + "," + firstName + " " +middleInitial + '.' );

        // concatenation -> is the process of joining two or more strings together
    }
}
