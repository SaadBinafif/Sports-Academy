package Indian_Warrior_Sport_Academy;

import java.util.Scanner;

public class sportsCategory 
{
    public static void sportsList() 
    {
        Scanner sc = new Scanner(System.in);
        
            System.out.println("\n==============================");
            System.out.println("********* Sports *********");
            System.out.println("==============================");
            System.out.println("Select a sport from the options below:");
            System.out.println("\t1. 100 Meter");
            System.out.println("\t2. 200 Meter");
            System.out.println("\t3. Javelin Throw");
            System.out.println("\t4. Discus Throw");
            System.out.println("\t5. Long Jump");
            System.out.println("\t6. Mixed Martial Arts (MMA)");
            System.out.println("\t7. Boxing");
            System.out.println("\t8. Wrestling");
            System.out.println("\t9. Gym (BodyBuilding)");
            System.out.println("\t0. Previous menu");
            System.out.println("\t100. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                	athleticSport hundredMeter = new athleticSport("100 Meter", 1500, "6 AM - 7 AM", "Mon-Fri");
                    hundredMeter.displayInfo();
                    break;
                case 2:
                	athleticSport twoHundredMeter = new athleticSport("200 Meter", 1500, "7 AM - 8 AM", "Mon-Fri");
                    twoHundredMeter.displayInfo();
                    break;
                case 3:
                	athleticSport javelinThrow = new athleticSport("Javelin Throw", 1500, "7 AM to 9 AM", "Monday to Saturday");
                	javelinThrow.displayInfo();
                    break;
                case 4:
                	athleticSport discussThrow = new athleticSport("Discus Throw", 1500, "6 AM to 8 AM", "Monday to Saturday");
                	discussThrow.displayInfo();
                    break; 
                case 5:
                	athleticSport longJump = new athleticSport("Long Jump", 1500, "6 AM to 8 AM", "Monday to Saturday");
                	longJump.displayInfo();
                    break;
                case 6:
                	combatSport mma = new combatSport("Mixed Martial Arts(MMA)", 2000, "6 AM to 8:30 AM", "Monday to Saturday");
                	mma.displayInfo();
                    break;
                case 7:
                	combatSport boxing = new combatSport("Boxing", 3000, "7 AM to 9:30 AM", "Monday to Saturday");
                	boxing.displayInfo();
                    break;
                case 8:
                	athleticSport wrestling = new athleticSport("Wrestling", 3000, "6 AM to 9:00 AM", "Monday to Saturday");
                	wrestling.displayInfo();
                    break;
                case 9:
                	combatSport gym = new combatSport("Gym (Bodybuilding and Fitness)", 3000, "7 AM to 9:30 AM", "Monday to Saturday");
                	gym.displayInfo();
                    break;
                case 0:
                    return;
                case 100:
                    System.out.println("Thank you for Visiting Indian Warrior Sports Academy 😊!!!");
                    System.exit(0);
                default:
                    System.out.println("Invalid Option. Please select a valid option.");
            }
        }
    }
