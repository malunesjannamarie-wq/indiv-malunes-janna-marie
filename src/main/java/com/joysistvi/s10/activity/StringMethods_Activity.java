
package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // 1. contains()
        // Checks if the string contains the word "SB19".
        String group = "My favorite group is SB19";
        System.out.println("contains(): " + group.contains("SB19"));


        // 2. endsWith()
        // Checks if the string ends with "P-pop".
        String music = "SB19 is a P-pop";
        System.out.println("endsWith(): " + music.endsWith("P-pop"));


        // 3. startsWith()
        // Checks if the string starts with "SB19".
        String song = "SB19 is my favorite group";
        System.out.println("startsWith(): " + song.startsWith("SB19"));


        // 4. indexOf()
        // Finds the position of the first occurrence of "love".
        String message = "I love SB19";
        System.out.println("indexOf(): " + message.indexOf("love"));


        // 5. trim()
        // Removes spaces at the beginning and end.
        String name = "   Pablo of SB19   ";
        System.out.println("trim(): " + name.trim());


        // 6. replace()
        // Replaces "SB19" with "Seventeen".
        String favorite = "I love SB19";
        System.out.println("replace(): " + favorite.replace("SB19", "Seventeen"));


        // 7. toCharArray()
        // Converts the string into an array of characters.
        String word = "SB19";
        char[] letters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));


        // 8. String.valueOf()
        // Converts an integer into a String.
        int age = 23;
        String ageString = String.valueOf(age);
        System.out.println("String.valueOf(): " + ageString);
    }
}
