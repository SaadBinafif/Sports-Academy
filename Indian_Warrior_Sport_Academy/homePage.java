package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class homePage 
{ 
    public static void displayMenu() 
    {
        Scanner sc = new Scanner(System.in);

        while (true) 
        {
            System.out.println("-----🏃🏋🏻🤾‍♂️🤸🏻‍♂️🏋🏽💪🏼⚽🏋🏻🏃🏽‍♀️⚽🏟🥅🥇🏓🤸🏼🏃🏋🏻🤾‍♂️🏋🏻🏃🏽‍♀️⚽🏟🥅🥇---------");
            System.out.println("\n\tWelcome to Indian Warrior Sports Academy\n");
            System.out.println("-----🏃🏋🏻🤾‍♂️🤸🏻‍♂️🏋🏽💪🏼⚽🏋🏻🏃🏽‍♀️⚽🏟🥅🥇🏓🤸🏼🏃🏋🏻🤾‍♂️🏋🏻🏃🏽‍♀️⚽🏟🥅🥇---------");
            System.out.println("==================================================");
            System.out.println("\nPlease Select your Option");
            System.out.println("\t1. Sports Categories");
            System.out.println("\t2. About Us");
            System.out.println("\t3. Create Account");
            System.out.println("\t4. Contact Us");
            System.out.println("\t100. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                    sportsCategory.sportsList();
                    break;
                case 2:
                    About.about_us();
                    break;
                case 3:
                	CreateAccount.createAccount();
                    break;
                case 4:
                    ContactUs.contact();
                    break;
                case 100:
                    System.out.println("Thank you for Visiting Indian Warrior Sports Academy 😊!!!");
                    return;
                default:
                    System.out.println("\nInvalid Option. Please select a valid option.\n");
            }
        }
        
    }
    
}
