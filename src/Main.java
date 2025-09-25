import java.util.Scanner;

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String partyAffiliation = "";

        System.out.println("Enter your party affiliation [D, R, I]: ");
        partyAffiliation = in.nextLine();

        if (partyAffiliation.equalsIgnoreCase("D"))
        {
            System.out.println("You get a Democratic Donkey!");
        }
        else if (partyAffiliation.equalsIgnoreCase("R"))
        {
            System.out.println("You get a Republican Elephant!");
        }
        else if (partyAffiliation.equalsIgnoreCase("I"))
        {
            System.out.println("You get an Independent Man!");
        }
        else
        {
            System.out.println("You have entered an invalid party affiliation: " + partyAffiliation);
            System.out.println("Please run the program again and enter a valid party affiliation");
            System.exit(0);
        }
    }