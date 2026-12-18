
package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        // 1. Math.abs()
        // Finds the positive difference between two prices.
        int priceDifference = -200;
        System.out.println("Math.abs(): " + Math.abs(priceDifference));

        // 2. Math.max()
        // Finds the more expensive product.
        int product1 = 500;
        int product2 = 800;
        System.out.println("Math.max(): " + Math.max(product1, product2));

        // 3. Math.min()
        // Finds the cheaper product.
        int item1 = 500;
        int item2 = 800;
        System.out.println("Math.min(): " + Math.min(item1, item2));

        // 4. Math.pow()
        // Calculates the quantity squared.
        System.out.println("Math.pow(): " + Math.pow(3, 2));

        // 5. Math.sqrt()
        // Finds the square root of a product value.
        System.out.println("Math.sqrt(): " + Math.sqrt(100));

        // 6. Math.round()
        // Rounds the discount to the nearest whole number.
        System.out.println("Math.round(): " + Math.round(15.7));

        // 7. Math.ceil()
        // Rounds up the number of products.
        System.out.println("Math.ceil(): " + Math.ceil(4.3));

        // 8. Math.floor()
        // Rounds down the product quantity.
        System.out.println("Math.floor(): " + Math.floor(4.8));

        // 9. Math.random()
        // Generates a random discount value from 0.0 to less than 1.0.
        System.out.println("Math.random(): " + Math.random());

        // 10. Math.exp()
        // Calculates the exponential value of a number.
        System.out.println("Math.exp(): " + Math.exp(2));

    }
}
