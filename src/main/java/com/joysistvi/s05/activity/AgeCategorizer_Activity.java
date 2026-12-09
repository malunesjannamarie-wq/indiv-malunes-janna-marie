package com.joysistvi.s05.activity;


public class AgeCategorizer_Activity {

    public static void main(String[] args) {
        // Declare and initialize age
        int age = 23;

        // Validate the age
        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            return;
        }

        // Categorize the age
        String category;

        if (age >= 0 && age <= 2) {
            category = "Baby";
        } else if (age >= 3 && age <= 12) {
            category = "Child";
        } else if (age >= 13 && age <= 19) {
            category = "Teenager";
        } else if (age >= 20 && age <= 29) {
            category = "Young Adult";
        } else if (age >= 30 && age <= 59) {
            category = "Adult";
        } else {
            category = "Senior";
        }

        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        System.out.println("Age: " + age);
        System.out.println("Category: " + category);

        System.out.println("=========================================");




    }

}