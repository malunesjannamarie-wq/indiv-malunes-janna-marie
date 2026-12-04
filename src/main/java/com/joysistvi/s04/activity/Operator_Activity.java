package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {
        int age = 18;
        boolean hasValidID = true;

        boolean allowedToEnter = age >= 18 && hasValidID;

        boolean isWeekend = true;
        boolean isHoliday = false;

        boolean noClasses = isWeekend || isHoliday;

        int score = 95;

        String gradeStatus = (score >= 75) ? "Passed" : "Failed";

        int num = 8500;
        int num2 = 5500;

        int largerNumber = (num > num2) ? num : num2;



        System.out.println("==========================================");
        System.out.println("   LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("==========================================");
        System.out.println("Allowed to enter event      :" +  allowedToEnter);
        System.out.println("No Classes Today            :" + noClasses);
        System.out.println("SB19 Fan quiz Result        :" + gradeStatus);
        System.out.println("Higher Ticket Price         :" + largerNumber);
        System.out.println("==========================================");
    }
}
