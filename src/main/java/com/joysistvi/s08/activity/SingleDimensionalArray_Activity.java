
package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Declare an array that stores 5 numbers
        int[] numbers = new int[5];

        // 2. Ask the user to enter 5 numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // 3. Display the entered numbers
        System.out.print("\nNumbers entered: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // 4. Calculate the sum
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("\nSum: " + sum);

        // 5. Calculate the average
        double average = (double) sum / numbers.length;

        System.out.println("Average: " + average);

        // 6. Find the highest and lowest numbers
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > highest) {
                highest = numbers[i];
            }

            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        input.close();
    }
}
