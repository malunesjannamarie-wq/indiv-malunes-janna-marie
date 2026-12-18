
package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // 1. Ask for the number of students and subjects
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int numberOfSubjects = input.nextInt();
        input.nextLine();

        // 2. Create arrays
        String[] studentNames = new String[numberOfStudents];
        String[] subjects = new String[numberOfSubjects];

        double[][] grades = new double[numberOfStudents][numberOfSubjects];

        // 3. Ask for subject names
        System.out.println("\nEnter subject names:");

        for (int j = 0; j < numberOfSubjects; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = input.nextLine();
        }

        // 4. Ask for student names and grades
        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = input.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.print(subjects[j] + ": ");
                grades[i][j] = input.nextDouble();

            }

            input.nextLine();
        }

        // 5. Display Grades Report
        System.out.println("\nGrades Report");

        // Display table headings
        System.out.printf("%-15s", "Student");

        for (int j = 0; j < numberOfSubjects; j++) {
            System.out.printf("%-15s", subjects[j]);
        }

        System.out.printf("%-15s%n", "Average");

        // Display student grades and averages
        for (int i = 0; i < numberOfStudents; i++) {

            double total = 0;

            System.out.printf("%-15s", studentNames[i]);

            for (int j = 0; j < numberOfSubjects; j++) {

                System.out.printf("%-15.2f", grades[i][j]);

                total += grades[i][j];
            }

            double average = total / numberOfSubjects;

            System.out.printf("%-15.2f%n", average);
        }

        input.close();
    }
}
