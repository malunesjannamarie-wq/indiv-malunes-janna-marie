package com.joysistvi.s04.activity;

public class LogicalOperator {

    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        int num = 50;
        int num2 = 100;

        // OR
        System.out.println(x < y && num > num2); // compound cond statement

        /* &&
            1st     2nd     Result
            T       T       T
            T       F       F
            F       T       F
            F       F       F
         */

        /* || OR
              1st     2nd     Result
              T       T       T
              T       F       T
              F       T       T
              F       F       F

         */


    }
}
