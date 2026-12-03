package com.joysistvi.s04.activity;

public class ExpensesCalculator_Activity {
    public static void main(String[] args) {
        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double foodAllowancePercentage = (foodAllowance / income) * 100;
        double transportationPercentage = (transportation / income) * 100;
        double rentPercentage = (rent / income) * 100;
        double utilityBillPercentage = (utilityBill / income) * 100;

        double totalExpenses = foodAllowance + transportation + rent + utilityBill;

        double remainingBalance = income - totalExpenses;

        System.out.println("===============================");
        System.out.println("  MONTHLY EXPENSE BREAKDOWN");
        System.out.println("===============================");

        System.out.printf("Total Income    :  %.2f%n" , income);
        System.out.println("-------------------------------");

        System.out.printf("Food Allowance       : %.1f%%%n" , foodAllowancePercentage);
        System.out.printf("Transportation       : %.1f%%%n" , transportationPercentage);
        System.out.printf("Rent                 : %.1f%%%n" , rentPercentage);
        System.out.printf("Utilitiy Bill        : %.1f%%%n" , utilityBillPercentage);
        System.out.println("-------------------------------");

        System.out.printf("Reamaining Balance   : %.1f%n" , remainingBalance);
        System.out.printf("===============================");



    }
}
