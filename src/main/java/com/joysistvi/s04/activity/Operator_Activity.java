package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {

        // Logical AND Operator
        int age = 18;
        boolean hasValidID = true;

        boolean allowedToEnter = age >= 18 && hasValidID;

        // Logical OR Operator
        boolean isWeekend = true;
        boolean isHoliday = false;

        boolean noClasses = isWeekend || isHoliday;

        // Ternary Operator - Pass or Fail
            int score = 95;

        String gradeStatus = (score >= 75) ? "Passed" : "Failed";

        // Ternary Operator - Larger Number
        int num = 25;
        int num2 = 40;

        int largerNumber = (num > num2) ? num : num2;


        // Display Output
        System.out.println("==========================================");
        System.out.println("   LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("==========================================");
        System.out.println("Allowed to Enter            :" +  allowedToEnter);
        System.out.println("No Classes Today            :" + noClasses);
        System.out.println("Grade Status                :" + gradeStatus);
        System.out.println("Larger Number               :" + largerNumber);
        System.out.println("==========================================");
    }
}
