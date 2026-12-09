
import java.util.Scanner;

public class LoadRegistration_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String ussdCode;

        // STEP 1: Dial USSD Code
        do {
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            ussdCode = input.nextLine();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD Code. Please try again.\n");
            }

        } while (!ussdCode.equals("*143#"));

        // STEP 2: Main Menu
        System.out.println("\n        * Load Registration *");
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.print("Enter a choice: ");

        int mainChoice = Integer.parseInt(input.nextLine());

        String[] promos = new String[3];
        String promoDescription = "";

        // STEP 3: Promo Menus
        switch (mainChoice) {

            case 1:
                System.out.println("\n        *** Go+ Promos ***");
                promos[0] = "Go+99";
                promos[1] = "Go+129";
                promos[2] = "Go+149";
                promoDescription = "Get 8 GB for all sites + 8GB";
                break;

            case 2:
                System.out.println("\n        *** Go Promos ***");
                promos[0] = "Go50";
                promos[1] = "Go90";
                promos[2] = "Go120";
                promoDescription = "Get data for your everyday browsing";
                break;

            case 3:
                System.out.println("\n        *** GoEXTRA Promos ***");
                promos[0] = "GoEXTRA99";
                promos[1] = "GoEXTRA129";
                promos[2] = "GoEXTRA149";
                promoDescription = "Get extra data for your online activities";
                break;

            case 4:
                System.out.println("\n        *** UNLI 5G Promos ***");
                promos[0] = "UNLI 5G 99";
                promos[1] = "UNLI 5G 149";
                promos[2] = "UNLI 5G 199";
                promoDescription = "Get unlimited 5G access";
                break;

            case 5:
                System.out.println("\n        *** ALLNET Promos ***");
                promos[0] = "ALLNET99";
                promos[1] = "ALLNET149";
                promos[2] = "ALLNET199";
                promoDescription = "Get data and all-network benefits";
                break;

            default:
                System.out.println("Invalid choice.");
                input.close();
                return;
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("    [" + (i + 1) + "] " + promos[i]);
        }

        System.out.print("Enter a choice: ");
        int promoChoice = Integer.parseInt(input.nextLine());

        if (promoChoice < 1 || promoChoice > 3) {
            System.out.println("Invalid choice.");
            input.close();
            return;
        }

        // STEP 4: Promo Details
        String selectedPromo = promos[promoChoice - 1];

        System.out.println("\n        *** " + selectedPromo + " Promo ***");
        System.out.println("-> " + promoDescription);
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Exit");
        System.out.print("Enter a choice: ");

        int actionChoice = Integer.parseInt(input.nextLine());

        if (actionChoice == 1) {
            System.out.println("\nYou are now subscribed to " + selectedPromo);
        } else if (actionChoice == 2) {
            System.out.println("Thank you for using Globe Services!");
        } else {
            System.out.println("Invalid choice.");
        }

        input.close();
    }
}
