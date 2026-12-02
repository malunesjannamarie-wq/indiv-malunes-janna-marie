package com.joysistvi.s03.activity;

public class DataType_Activity {
    public static void main(String[] args) {
        String groupName = "SEVENTEEN";
        char fandom = 'C';
        byte members = 13;
        short debutYear = 2015;
        int totalMembers = 13;
        long totalCarats = 10000000000L;
        float albumRating = 10.0f;
        double favoriteSongRating = 10.00;
        boolean isCarat = true;

        System.out.println("======================================");
        System.out.println("     JAVA DATA TYPES ACTIVITY");
        System.out.println("======================================");

        System.out.println("K-pop Group (String)            : "  + groupName);
        System.out.println("Fandom Initial (Char)           : "  + fandom);
        System.out.println("Number of Members (byte)        : "  + members);
        System.out.println("Debut Year (short)              : "  + debutYear);
        System.out.println("Total Members (int)             : "  + totalMembers);
        System.out.println("CARAT Family (long)             : "  + totalCarats);
        System.out.println("Album Rating (float)            : "  + albumRating);
        System.out.println("Favorite Album (double)         : "  + favoriteSongRating);
        System.out.println("Am I a CARAT? (boolean)         : "  + isCarat);

        System.out.println("======================================");
        System.out.println("       SAY THE NAME, SEVENTEEN!       ");
        System.out.println("======================================");
    }
}
